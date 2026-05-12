import { StatusBar } from 'expo-status-bar';
import { Image, Pressable, SafeAreaView, ScrollView, StyleSheet, Text, View } from 'react-native';

export default function App() {
  return (
    <SafeAreaView style={styles.safeArea}>
      <StatusBar style="light" />
      <View style={styles.glowTop} />
      <View style={styles.glowBottom} />

      <ScrollView contentContainerStyle={styles.container} showsVerticalScrollIndicator={false}>
        <View style={styles.topBar}>
          <View>
            <Text style={styles.kicker}>LOCAL HOME SERVICES</Text>
            <Text style={styles.brand}>Kaushalya Karnataka</Text>
          </View>
          <View style={styles.avatar}>
            <Text style={styles.avatarText}>KK</Text>
          </View>
        </View>

        <View style={styles.heroCard}>
          <View style={styles.badgeRow}>
            <View style={styles.badgeSoft}>
              <Text style={styles.badgeSoftText}>Verified workers</Text>
            </View>
            <View style={styles.badgeAccent}>
              <Text style={styles.badgeAccentText}>Fast booking</Text>
            </View>
          </View>

          <View style={styles.imageWrap}>
            <View style={styles.imageGlow} />
            <Image source={require('./assets/icon.png')} style={styles.heroImage} />
          </View>

          <Text style={styles.title}>Book trusted local services with a cleaner experience.</Text>
          <Text style={styles.subtitle}>
            Electricians, plumbers, cleaners, painters, and more in one calm, high-clarity app.
          </Text>

          <View style={styles.buttonRow}>
            <Pressable style={styles.primaryButton}>
              <Text style={styles.primaryButtonText}>Start Booking</Text>
            </Pressable>
            <Pressable style={styles.secondaryButton}>
              <Text style={styles.secondaryButtonText}>Explore Services</Text>
            </Pressable>
          </View>
        </View>

        <View style={styles.quickCard}>
          <View style={styles.sectionHeader}>
            <Text style={styles.sectionTitle}>Today&apos;s quick access</Text>
            <Text style={styles.sectionHint}>Most used categories near you</Text>
          </View>
          <View style={styles.quickGrid}>
            <QuickTile label="Electrician" value="2 hrs" />
            <QuickTile label="Plumber" value="1.5 hrs" />
            <QuickTile label="Cleaner" value="Same day" />
            <QuickTile label="Painter" value="Morning" />
          </View>
        </View>

        <View style={styles.statsRow}>
          <StatCard value="24/7" label="Support" />
          <StatCard value="4.8" label="Rated" />
          <StatCard value="100+" label="Professionals" />
        </View>

        <View style={styles.sectionCard}>
          <Text style={styles.sectionTitle}>Popular services</Text>
          <View style={styles.chipWrap}>
            {['Electrician', 'Plumber', 'Painter', 'Cleaner', 'Appliance Repair', 'Carpenter'].map(
              (service) => (
                <View key={service} style={styles.chip}>
                  <Text style={styles.chipText}>{service}</Text>
                </View>
              )
            )}
          </View>
        </View>
      </ScrollView>
    </SafeAreaView>
  );
}

function QuickTile({ label, value }: { label: string; value: string }) {
  return (
    <View style={styles.quickTile}>
      <Text style={styles.quickValue}>{value}</Text>
      <Text style={styles.quickLabel}>{label}</Text>
    </View>
  );
}

function StatCard({ value, label }: { value: string; label: string }) {
  return (
    <View style={styles.statCard}>
      <Text style={styles.statValue}>{value}</Text>
      <Text style={styles.statLabel}>{label}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  safeArea: {
    flex: 1,
    backgroundColor: '#F3F7F4',
  },
  glowTop: {
    position: 'absolute',
    top: -60,
    right: -50,
    width: 220,
    height: 220,
    borderRadius: 110,
    backgroundColor: 'rgba(34, 197, 94, 0.12)',
  },
  glowBottom: {
    position: 'absolute',
    bottom: 120,
    left: -100,
    width: 240,
    height: 240,
    borderRadius: 120,
    backgroundColor: 'rgba(15, 23, 42, 0.05)',
  },
  container: {
    padding: 20,
    gap: 16,
    paddingBottom: 28,
  },
  topBar: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginTop: 4,
  },
  kicker: {
    color: '#16A34A',
    fontSize: 11,
    fontWeight: '800',
    letterSpacing: 1.4,
  },
  brand: {
    color: '#0F172A',
    fontSize: 24,
    fontWeight: '900',
    marginTop: 4,
    letterSpacing: -0.5,
  },
  avatar: {
    width: 46,
    height: 46,
    borderRadius: 23,
    backgroundColor: '#0F172A',
    alignItems: 'center',
    justifyContent: 'center',
  },
  avatarText: {
    color: '#FFFFFF',
    fontSize: 14,
    fontWeight: '900',
  },
  heroCard: {
    borderRadius: 32,
    backgroundColor: '#0F172A',
    padding: 20,
    shadowColor: '#0F172A',
    shadowOpacity: 0.18,
    shadowRadius: 28,
    shadowOffset: { width: 0, height: 18 },
    elevation: 8,
  },
  badgeRow: {
    flexDirection: 'row',
    gap: 8,
    marginBottom: 16,
  },
  badgeSoft: {
    backgroundColor: 'rgba(255,255,255,0.12)',
    paddingHorizontal: 12,
    paddingVertical: 7,
    borderRadius: 999,
  },
  badgeAccent: {
    backgroundColor: 'rgba(34, 197, 94, 0.16)',
    paddingHorizontal: 12,
    paddingVertical: 7,
    borderRadius: 999,
  },
  badgeSoftText: {
    color: '#DFF5E2',
    fontSize: 12,
    fontWeight: '700',
  },
  badgeAccentText: {
    color: '#BBF7D0',
    fontSize: 12,
    fontWeight: '700',
  },
  imageWrap: {
    height: 170,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: 8,
  },
  imageGlow: {
    position: 'absolute',
    width: 150,
    height: 150,
    borderRadius: 75,
    backgroundColor: 'rgba(34, 197, 94, 0.20)',
  },
  heroImage: {
    width: 130,
    height: 130,
  },
  title: {
    color: '#FFFFFF',
    fontSize: 30,
    lineHeight: 36,
    fontWeight: '900',
    letterSpacing: -0.6,
  },
  subtitle: {
    color: '#CBD5E1',
    fontSize: 15,
    lineHeight: 23,
    marginTop: 10,
  },
  buttonRow: {
    flexDirection: 'row',
    gap: 12,
    marginTop: 18,
  },
  primaryButton: {
    flex: 1,
    backgroundColor: '#22C55E',
    paddingVertical: 15,
    borderRadius: 18,
    alignItems: 'center',
  },
  primaryButtonText: {
    color: '#052E16',
    fontWeight: '900',
  },
  secondaryButton: {
    flex: 1,
    borderColor: 'rgba(255,255,255,0.18)',
    borderWidth: 1,
    paddingVertical: 15,
    borderRadius: 18,
    alignItems: 'center',
  },
  secondaryButtonText: {
    color: '#FFFFFF',
    fontWeight: '800',
  },
  quickCard: {
    backgroundColor: '#FFFFFF',
    borderRadius: 28,
    padding: 18,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  sectionHeader: {
    marginBottom: 14,
  },
  sectionTitle: {
    color: '#0F172A',
    fontSize: 18,
    fontWeight: '800',
  },
  sectionHint: {
    color: '#64748B',
    marginTop: 4,
    fontSize: 13,
  },
  quickGrid: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 10,
  },
  quickTile: {
    width: '48%',
    backgroundColor: '#F8FAFC',
    borderRadius: 20,
    borderWidth: 1,
    borderColor: '#E2E8F0',
    padding: 14,
  },
  quickValue: {
    color: '#16A34A',
    fontSize: 18,
    fontWeight: '900',
  },
  quickLabel: {
    color: '#0F172A',
    marginTop: 4,
    fontSize: 13,
    fontWeight: '700',
  },
  statsRow: {
    flexDirection: 'row',
    gap: 12,
  },
  statCard: {
    flex: 1,
    backgroundColor: '#FFFFFF',
    borderRadius: 22,
    paddingVertical: 18,
    paddingHorizontal: 14,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  statValue: {
    color: '#0F172A',
    fontSize: 20,
    fontWeight: '900',
  },
  statLabel: {
    color: '#64748B',
    marginTop: 4,
    fontSize: 12,
    fontWeight: '600',
  },
  sectionCard: {
    backgroundColor: '#FFFFFF',
    borderRadius: 24,
    padding: 18,
    borderWidth: 1,
    borderColor: '#E5E7EB',
  },
  chipWrap: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 10,
    marginTop: 14,
  },
  chip: {
    backgroundColor: '#F8FAFC',
    borderRadius: 999,
    borderWidth: 1,
    borderColor: '#E2E8F0',
    paddingHorizontal: 14,
    paddingVertical: 10,
  },
  chipText: {
    color: '#0F172A',
    fontSize: 13,
    fontWeight: '600',
  },
});
