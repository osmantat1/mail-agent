'use client';

import { useEffect, useState } from 'react';
import { StatsCard } from '@/components/StatsCard';
import { EmailTable } from '@/components/EmailTable';
import { getEmails, Email } from '@/lib/api';
import { Mail, Clock, Send, AlertTriangle } from 'lucide-react';

export default function Home() {
  const [emails, setEmails] = useState<Email[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getEmails().then((data) => {
      setEmails(data);
      setLoading(false);
    }).catch(err => {
      console.error(err);
      setLoading(false);
    });
  }, []);

  const stats = {
    total: emails.length,
    pending: emails.filter((e) => e && e.status === 'BEKLIYOR').length,
    sent: emails.filter((e) => e && e.status === 'GONDERILDI').length,
    errors: emails.filter((e) => e && e.status === 'HATA').length,
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <h1 className="text-3xl font-bold tracking-tight">Dashboard</h1>
      </div>

      <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-4">
        <StatsCard title="Total" value={stats.total} icon={Mail} />
        <StatsCard title="Pending" value={stats.pending} icon={Clock} description="Waiting for approval" />
        <StatsCard title="Sent" value={stats.sent} icon={Send} />
        <StatsCard title="Errors" value={stats.errors} icon={AlertTriangle} description="Needs attention" />
      </div>

      <div className="rounded-lg border bg-card text-card-foreground shadow-sm p-6">
        <h2 className="text-lg font-semibold mb-4">Recent Activity</h2>
        {loading ? (
           <div className="space-y-2">
             <div className="h-8 bg-muted rounded animate-pulse" />
             <div className="h-8 bg-muted rounded animate-pulse" />
             <div className="h-8 bg-muted rounded animate-pulse" />
           </div>
        ) : (
          <EmailTable emails={emails.slice(0, 5)} />
        )}
      </div>
    </div>
  );
}
