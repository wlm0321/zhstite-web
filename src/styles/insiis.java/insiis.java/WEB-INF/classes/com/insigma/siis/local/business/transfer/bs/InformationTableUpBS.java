/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.transfer.bs.InfomationTableDTO;
/*     */ import com.insigma.siis.local.business.transfer.entity.HeadEntity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC89;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC90entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC91;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC91entity;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC91;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.PingBaoWenTi;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldagetransoutapply.AccountInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InformationTableUpBS
/*     */ {
/*     */   private Long aaz308;
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  62 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/*  65 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAaz308() {
/*  68 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/*  71 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public String checkIc03(Long aac001) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     List<BigDecimal> li_aaz159 = sess.createSQLQuery("select aaz159 from ac02 where aac001=" + aac001 + " and aae140='10' and aac008='4'").list();
/*  76 */     if (li_aaz159.size() == 0) throw new AppException("姝や汉娌℃湁浼佷笟鍏昏€佹垨浼佷笟鍏昏€佹湭缁堟"); 
/*  77 */     Long aaz159 = Long.valueOf(((BigDecimal)li_aaz159.get(0)).longValue());
/*  78 */     List<Ic03> li_ic03 = sess.createQuery("from Ic03 where eac071 in('2','3','7','8') and aac001=" + aac001 + " and aaz159=" + aaz159).list();
/*  79 */     if (li_ic03.size() > 0)
/*     */     {
/*  81 */       throw new AppException("姝や汉宸插仛杞嚭");
/*     */     }
/*  83 */     List<IC90> li_ic90 = sess.createQuery("from IC90 where aac001=" + aac001 + " and lxhlx='T01021'").list();
/*  84 */     if (li_ic90.size() > 0) {
/*  85 */       throw new AppException("姝や汉宸插仛杞嚭鏈鏍?);
/*     */     }
/*  87 */     return null;
/*     */   }
/*     */   public List<InfomationTableDTO> seleInfo(String aae270, String aae135) throws AppException {
/*  90 */     HBSession sess = HBUtil.getHBSession();
/*  91 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/*  92 */     if (li_ac01.size() <= 0) {
/*  93 */       throw new AppException("鏌ユ棤姝や汉");
/*     */     }
/*  95 */     List<BigDecimal> li_aaz159 = sess.createSQLQuery("select aaz159 from ac02 where aac001=" + ((Ac01)li_ac01.get(0)).getAac001() + " and aae140='10' and aac008='4'").list();
/*  96 */     if (li_aaz159.size() == 0) throw new AppException("姝や汉娌℃湁浼佷笟鍏昏€佹垨浼佷笟鍏昏€佹湭缁堟"); 
/*  97 */     Long aaz159 = Long.valueOf(((BigDecimal)li_aaz159.get(0)).longValue());
/*     */     
/*  99 */     String aa = null;
/* 100 */     List<AccountInfoDTO> li_ai = getAccountInfo(((Ac01)li_ac01.get(0)).getAac001(), aaz159);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     List<InfomationTableDTO> li_ic91 = new ArrayList<InfomationTableDTO>();
/* 109 */     Long long_1 = DateFactory.getAaz341();
/* 110 */     List<String> li_aab004 = sess.createSQLQuery("select b.aab004 from ac20 a,ae10 b where a.aaz001=b.aaz001 and aaz159=" + aaz159).list();
/* 111 */     String aab004 = li_aab004.get(0);
/* 112 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 113 */     for (int i = 0; i < li_ai.size(); i++) {
/* 114 */       InfomationTableDTO ic91 = new InfomationTableDTO();
/*     */       
/* 116 */       ic91.setAaz341f((String)long_1);
/* 117 */       ic91.setAab004(aab004);
/* 118 */       ic91.setAac001((String)((Ac01)li_ac01.get(0)).getAac001());
/* 119 */       ic91.setAae011(aae011);
/* 120 */       List<IC89> li = sess.createQuery("from IC89 where aae270='" + aae270 + "' and aac002='" + aae135 + "' and lxhlx2='T0101'").list();
/* 121 */       if (li.size() > 0)
/* 122 */       { ic91.setAae270(((IC89)li.get(0)).getAae270());
/* 123 */         ic91.setAab299(((IC89)li.get(0)).getAab301());
/* 124 */         ic91.setAab301(((IC89)li.get(0)).getAab299());
/* 125 */         ic91.setAae405(DateFactory.getAae270());
/* 126 */         ic91.setAae140(((IC89)li.get(0)).getAae140());
/* 127 */         ic91.setAac006(((Ac01)li_ac01.get(0)).getAac006());
/* 128 */         ic91.setAac010(((Ac01)li_ac01.get(0)).getAac010()); }
/* 129 */       else { throw new AppException("鏈笅杞芥浜鸿仈绯诲嚱"); }
/* 130 */        ic91.setAab300("鍢夊叴甯傛湰绾?);
/* 131 */       ic91.setAae001(Long.valueOf(Long.parseLong(((AccountInfoDTO)li_ai.get(i)).getNd())));
/* 132 */       String[] aae = ((AccountInfoDTO)li_ai.get(i)).getSj().split("~");
/* 133 */       if (aae.length == 0) { ic91.setAae041(Long.valueOf(0L)); ic91.setAae042(Long.valueOf(0L)); }
/* 134 */        if (aae.length == 2) {
/* 135 */         if (!aae[0].equals(""))
/* 136 */           ic91.setAae041(Long.valueOf(Long.parseLong(aae[0]))); 
/* 137 */         if (!aae[1].equals(""))
/* 138 */           ic91.setAae042(Long.valueOf(Long.parseLong(aae[1]))); 
/* 139 */       }  if (aae.length == 1 && 
/* 140 */         !aae[0].equals("")) {
/* 141 */         ic91.setAae041(Long.valueOf(Long.parseLong(aae[0])));
/*     */       }
/* 143 */       ic91.setAae202(Long.valueOf(Long.parseLong(((AccountInfoDTO)li_ai.get(i)).getYs())));
/* 144 */       ic91.setAae180(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getYjs())));
/* 145 */       ic91.setAaa042(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getDwbl())));
/* 146 */       ic91.setAaa043(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getDwhrgz())));
/* 147 */       ic91.setAaa041(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getGrbl())));
/* 148 */       if (((AccountInfoDTO)li_ai.get(i)).getXj1() != null && !((AccountInfoDTO)li_ai.get(i)).getXj1().equals("") && !((AccountInfoDTO)li_ai.get(i)).getXj1().equals("0"))
/* 149 */         if (((AccountInfoDTO)li_ai.get(i)).getXj1().substring(1, 2).equals("."))
/* 150 */         { ic91.setAae381(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getXj1()))); }
/* 151 */         else { ic91.setAae381(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getXj1()))); }
/*     */          
/* 153 */       if (((AccountInfoDTO)li_ai.get(i)).getGr1() != null && !((AccountInfoDTO)li_ai.get(i)).getGr1().equals("") && !((AccountInfoDTO)li_ai.get(i)).getGr1().equals("0"))
/* 154 */         if (((AccountInfoDTO)li_ai.get(i)).getGr1().substring(0, 1).equals("."))
/* 155 */         { ic91.setAae264(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getGr1()))); }
/* 156 */         else { ic91.setAae264(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getGr1()))); }
/*     */          
/* 158 */       if (((AccountInfoDTO)li_ai.get(i)).getXj2() != null && !((AccountInfoDTO)li_ai.get(i)).getXj2().equals("") && !((AccountInfoDTO)li_ai.get(i)).getXj2().equals("0"))
/* 159 */         if (((AccountInfoDTO)li_ai.get(i)).getXj2().substring(0, 1).equals("."))
/* 160 */         { ic91.setAae269(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getXj2()))); }
/* 161 */         else { ic91.setAae269(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getXj2()))); }
/*     */          
/* 163 */       if (((AccountInfoDTO)li_ai.get(i)).getGr2() != null && !((AccountInfoDTO)li_ai.get(i)).getGr2().equals("") && !((AccountInfoDTO)li_ai.get(i)).getGr2().equals("0"))
/* 164 */         if (((AccountInfoDTO)li_ai.get(i)).getGr2().substring(0, 1).equals("."))
/* 165 */         { ic91.setAae265(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getGr2()))); }
/* 166 */         else { ic91.setAae265(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getGr2()))); }
/*     */          
/* 168 */       if (((AccountInfoDTO)li_ai.get(i)).getXj3() != null && !((AccountInfoDTO)li_ai.get(i)).getXj3().equals("") && !((AccountInfoDTO)li_ai.get(i)).getXj3().equals("0"))
/* 169 */         if (((AccountInfoDTO)li_ai.get(i)).getXj3().substring(0, 1).equals("."))
/* 170 */         { ic91.setAae382(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getXj3()))); }
/* 171 */         else { ic91.setAae382(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getXj3()))); }
/*     */          
/* 173 */       if (((AccountInfoDTO)li_ai.get(i)).getGr3() != null && !((AccountInfoDTO)li_ai.get(i)).getGr3().equals("") && !((AccountInfoDTO)li_ai.get(i)).getGr3().equals("0"))
/* 174 */         if (((AccountInfoDTO)li_ai.get(i)).getGr3().substring(0, 1).equals("."))
/* 175 */         { ic91.setAae273(Double.valueOf(Double.parseDouble("0" + ((AccountInfoDTO)li_ai.get(i)).getGr3()))); }
/* 176 */         else { ic91.setAae273(Double.valueOf(Double.parseDouble(((AccountInfoDTO)li_ai.get(i)).getGr3()))); }
/*     */          
/* 178 */       ic91.setAae013("澶囨敞鏍?);
/* 179 */       li_ic91.add(ic91);
/*     */     } 
/* 181 */     return li_ic91;
/*     */   }
/*     */   public List<AccountInfoDTO> getAccountInfo(Long aac001, Long aaz159) throws AppException {
/* 184 */     Calendar cal = Calendar.getInstance();
/* 185 */     int myyear = cal.get(1);
/* 186 */     String dnnd = Integer.toString(myyear);
/* 187 */     List<AccountInfoDTO> aiLst = new ArrayList<AccountInfoDTO>();
/* 188 */     String sqlaa = "With aa As (select aaa027,aac001,aae001,jf,mons,aic020,dwhr,person,org from (select aaa027,aac001,aae001,aae077,jf,sum(mons) mons,round(aic020/decode(sum(mons),0,1,sum(mons)),2) aic020,decode(aae077,'1998',0.07,'1999',0.07,'2000',0.06,'2001',0.05,'2002',0.04,'2003',0.04,'2004',0.03,'2005',0.03,0) dwhr,avg(person) person,avg(org) org from(select a.aaa027,a.aac001,a.aae001,aae077,min(a.mon)||'~'||max(a.mon) jf,sum(a.eac003) mons,sum(a.aic020) aic020,sum(aae022) aae022,round(sum(aae022)/decode(sum(aic020),0,1,sum(aic020)),6) person,org from (select aaa027,aac001,aae001,aae077,mon,Personcalculate.f_Isnextaca6(aac001,mon,aae077||'12',aae140,aic020,'0') monmax,sum(eac003) eac003,sum(aae022) aae022,sum(aic020) aic020,avg(org) org,aae140 from(select aaa027,aac001,aae079 aae001,aae077,aae003 mon,aae140,sum(eac003) eac003,sum(aae022) aae022,sum(aic020) aic020,avg(org) org from (select nvl(c.aaa027,330400) aaa027,c.aac001,c.aae003,substr(c.aae003,0,4) aae077,to_char(c.aae079,'yyyy') aae079,c.eac003,decode(b.eab014,'8',c.aae020+c.aae022,c.aae022) aae022,c.aic020 aic020,c.aae140 aae140, decode(b.eab014,'8',0,decode(c.aic020,0,decode(substr(c.aae003,0,4),2010,(decode(substr(c.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20), decode(sign(substr(c.aae003,0,4)-2010),1, round(c.aae020/c.aic020,2),decode(substr(c.aae003,0,4),2010,(decode(substr(c.aae003,5,2),1,0.15,2,0.15,3,0.15,0.14)),2009,0.15,2008,0.18,0.20)))) org from ac43 c,ab01 b where c.aaz159=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 202 */       aaz159 + 
/* 203 */       " and c.aae017='0' and c.eac002='0' and c.aaz001=b.aaz001  " + 
/*     */       
/* 205 */       " union all select '330400' aaa027, c.aac001, to_number(c.aae001 || '12') aae003, ''||c.aae001 aae077, ''||c.aae001 aae079," + 
/* 206 */       " 0 eac003, 0 aae022, 0 aic020, c.aaa119 aae140, 0 org from ic02 c  where c.aaz159 = " + aaz159 + 
/* 207 */       " and not exists (select 1 from ac43 d where d.aaz159 = c.aaz159 and d.eac002='0' and d.aae003 = c.aae001 || '12' and to_char(d.aae079,'yyyy')=c.aae001) and aae001 < to_char(sysdate, 'yyyy'))" + 
/*     */       
/* 209 */       "group by aaa027,aac001,aae077,aae079,aae003,aae140) group by aac001,aae001,aae077,aaa027,mon,aae140,aic020 order by aae001) a " + 
/* 210 */       "group by a.aac001,a.aic020,org,a.aae001,aae077,a.aaa027,a.monmax  order by a.aae001 ) " + 
/* 211 */       "group by aac001,aae001,jf,aic020,aaa027,aae077)) ";
/*     */     
/* 213 */     String sql01 = "select decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499')) 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499'))) 鍚嶇О,i.aae001 骞村害,nvl(a1.jf,'') 鏃堕棿,a1.mons 鏈堟暟,a1.aic020 鏈堝熀鏁?a1.org 鍗曚綅姣斾緥,a1.dwhr 鍗曚綅鍒掑叆涓笎,a1.person*1 涓汉姣斾緥,decode(a1.jf,a2.jf,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022),null) 灏忚1,decode(a1.jf,a2.jf,(i.aae264+i.eac017+i.eac022),null) 涓汉1,decode(a1.jf,a2.jf,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024),null) 灏忚2,decode(a1.jf,a2.jf,(i.aae265+i.eac018+i.eac024),null) 涓汉2,decode(a1.jf,a2.jf,(i.eac027+i.eac029+i.eac028+i.eac030),null) 灏忚3,decode(a1.jf,a2.jf,(i.eac028+i.eac030),null) 涓汉3 from ic02 i,aa a1,(select aae001,max(jf) jf from aa group by aae001) a2 where i.aac001=a1.aac001(+) and i.aae001=a1.aae001(+) and i.aae001=a2.aae001(+) and i.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 226 */       aac001 + " " + 
/* 227 */       "and i.aaz159=" + aaz159 + " " + 
/* 228 */       "and i.aae001>=1998 " + 
/* 229 */       "and ((i.aic079<>0 or i.eac013<>0) or i.aae001<to_char(sysdate,'yyyy'))";
/*     */     
/* 231 */     String sql02 = "select 鍖轰唬鐮?鍚嶇О,骞村害,max(鏃堕棿) 鏃堕棿,sum(nvl(鏈堟暟,0)) 鏈堟暟,sum(nvl(鏈堝熀鏁?0)) 鏈堝熀鏁?sum(nvl(鍗曚綅姣斾緥,0)) 鍗曚綅姣斾緥,sum(nvl(鍗曚綅鍒掑叆涓笎,0)) 鍗曚綅鍒掑叆涓笎,sum(nvl(涓汉姣斾緥,0)) 涓汉姣斾緥,灏忚1,涓汉1,灏忚2,涓汉2,灏忚3,涓汉3 from (select decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499')) 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', decode(aaa027,'330400','330499',0,'330499',nvl(aaa027,'330499'))) 鍚嶇О,i.aae001 骞村害,nvl(a1.jf,'') 鏃堕棿,a1.mons 鏈堟暟,a1.aic020 鏈堝熀鏁?a1.org 鍗曚綅姣斾緥,a1.dwhr 鍗曚綅鍒掑叆涓笎,a1.person*1 涓汉姣斾緥,decode(a1.jf,a2.jf,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022),null) 灏忚1,decode(a1.jf,a2.jf,(i.aae264+i.eac017+i.eac022),null) 涓汉1,decode(a1.jf,a2.jf,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024),null) 灏忚2,decode(a1.jf,a2.jf,(i.aae265+i.eac018+i.eac024),null) 涓汉2,decode(a1.jf,a2.jf,(i.eac027+i.eac029+i.eac028+i.eac030),null) 灏忚3,decode(a1.jf,a2.jf,(i.eac028+i.eac030),null) 涓汉3 from ic02 i,aa a1,(select aae001,max(jf) jf from aa group by aae001) a2 where i.aac001=a1.aac001(+) and i.aae001=a1.aae001(+) and i.aae001=a2.aae001(+) and i.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 247 */       aac001 + " " + 
/* 248 */       "and i.aaz159=" + aaz159 + " " + 
/* 249 */       "and i.aae001<1998";
/*     */     
/* 251 */     String sql03 = "select '330499' 鍖轰唬鐮?Sbp_Public.f_Get_Codeview('AAA027', '330499') 鍚嶇О,c.aae001 骞村害,c.aae001||decode(sign(c.aic079-3),1,to_char('0'||(13-c.aic079)),to_char(13-c.aic079))||'~'||c.aae001||'12' 鏃堕棿,c.aic079 鏈堟暟,c.aic020 鏈堝熀鏁?0.20 鍗曚綅姣斾緥,0 鍗曚綅鍒掑叆涓笎,decode(c.aic080,0,null,round(i.aae264/c.aic080,6))*1 涓汉姣斾緥,(i.aae262+i.eac033+i.eac021+i.aae264+i.eac017+i.eac022) 灏忚1,(i.aae264+i.eac017+i.eac022) 涓汉1,(i.aae263+i.eac034+i.eac023+i.aae265+i.eac018+i.eac024) 灏忚2,(i.aae265+i.eac018+i.eac024) 涓汉2,(i.eac027+i.eac029+i.eac028+i.eac030) 灏忚3,(i.eac028+i.eac030) 涓汉3 from ica5 c,ic02 i where c.aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 260 */       aac001 + " and c.aac001=i.aac001(+) and c.aae001<1998 and c.aae001=i.aae001(+) " + 
/* 261 */       "order by 骞村害,鏃堕棿) " + 
/* 262 */       "group by 鍖轰唬鐮?鍚嶇О,骞村害,灏忚1,涓汉1,灏忚2,涓汉2,灏忚3,涓汉3  order by 骞村害,鏃堕棿";
/* 263 */     String sql = String.valueOf(sqlaa) + sql01 + " union all " + sql02 + " union all " + sql03;
/* 264 */     System.out.println(sql);
/* 265 */     HBSession sess = HBUtil.getHBSession();
/* 266 */     CommonQueryBS query = new CommonQueryBS();
/* 267 */     query.setConnection(sess.connection());
/* 268 */     query.setQuerySQL(sql);
/* 269 */     Vector<?> vector = query.query();
/* 270 */     Iterator<?> iterator = vector.iterator();
/* 271 */     if (iterator != null)
/*     */     {
/* 273 */       while (iterator.hasNext()) {
/*     */         
/* 275 */         HashMap tmp = (HashMap)iterator.next();
/* 276 */         String qdm = "";
/* 277 */         if (tmp.get("鍖轰唬鐮?) != null && !"".equals(tmp.get("鍖轰唬鐮?))) {
/* 278 */           qdm = tmp.get("鍖轰唬鐮?).toString();
/*     */         }
/* 280 */         String mc = "";
/* 281 */         if (tmp.get("鍚嶇О") != null && !"".equals(tmp.get("鍚嶇О"))) {
/* 282 */           mc = tmp.get("鍚嶇О").toString();
/*     */         }
/* 284 */         String nd = "";
/* 285 */         if (tmp.get("骞村害") != null && !"".equals(tmp.get("骞村害"))) {
/* 286 */           nd = tmp.get("骞村害").toString();
/*     */         }
/* 288 */         String sj = "";
/* 289 */         if (tmp.get("鏃堕棿") != null && !"".equals(tmp.get("鏃堕棿"))) {
/* 290 */           sj = tmp.get("鏃堕棿").toString();
/*     */         }
/* 292 */         String ys = "";
/* 293 */         if (tmp.get("鏈堟暟") != null && !"".equals(tmp.get("鏈堟暟"))) {
/* 294 */           ys = tmp.get("鏈堟暟").toString();
/*     */         }
/* 296 */         String yjs = "";
/* 297 */         if (tmp.get("鏈堝熀鏁?) != null && !"".equals(tmp.get("鏈堝熀鏁?))) {
/* 298 */           yjs = tmp.get("鏈堝熀鏁?).toString();
/*     */         }
/* 300 */         String dwbl = "";
/* 301 */         if (tmp.get("鍗曚綅姣斾緥") != null && !"".equals(tmp.get("鍗曚綅姣斾緥"))) {
/* 302 */           dwbl = tmp.get("鍗曚綅姣斾緥").toString();
/*     */         }
/* 304 */         String dwhrgz = "";
/* 305 */         if (tmp.get("鍗曚綅鍒掑叆涓笎") != null && !"".equals(tmp.get("鍗曚綅鍒掑叆涓笎"))) {
/* 306 */           dwhrgz = tmp.get("鍗曚綅鍒掑叆涓笎").toString();
/*     */         }
/* 308 */         String grbl = "";
/* 309 */         if (tmp.get("涓汉姣斾緥") != null && !"".equals(tmp.get("涓汉姣斾緥"))) {
/* 310 */           grbl = tmp.get("涓汉姣斾緥").toString();
/*     */         }
/* 312 */         String xj1 = "";
/* 313 */         if (tmp.get("灏忚1") != null && !"".equals(tmp.get("灏忚1"))) {
/* 314 */           xj1 = tmp.get("灏忚1").toString();
/*     */         }
/* 316 */         String gr1 = "";
/* 317 */         if (tmp.get("涓汉1") != null && !"".equals(tmp.get("涓汉1"))) {
/* 318 */           gr1 = tmp.get("涓汉1").toString();
/*     */         }
/* 320 */         String xj2 = "";
/* 321 */         if (tmp.get("灏忚2") != null && !"".equals(tmp.get("灏忚2"))) {
/* 322 */           xj2 = tmp.get("灏忚2").toString();
/*     */         }
/* 324 */         String gr2 = "";
/* 325 */         if (tmp.get("涓汉2") != null && !"".equals(tmp.get("涓汉2"))) {
/* 326 */           gr2 = tmp.get("涓汉2").toString();
/*     */         }
/* 328 */         String xj3 = "";
/* 329 */         if (tmp.get("灏忚3") != null && !"".equals(tmp.get("灏忚3"))) {
/* 330 */           xj3 = tmp.get("灏忚3").toString();
/*     */         }
/* 332 */         String gr3 = "";
/* 333 */         if (tmp.get("涓汉3") != null && !"".equals(tmp.get("涓汉3"))) {
/* 334 */           gr3 = tmp.get("涓汉3").toString();
/*     */         }
/* 336 */         String bz = "";
/*     */         
/* 338 */         AccountInfoDTO dto = new AccountInfoDTO();
/* 339 */         dto.setQdm(qdm);
/* 340 */         dto.setMc(mc);
/* 341 */         dto.setNd(nd);
/* 342 */         dto.setSj(sj);
/* 343 */         dto.setYs(ys);
/* 344 */         dto.setYjs(yjs);
/* 345 */         dto.setDwbl(dwbl);
/* 346 */         dto.setDwhrgz(dwhrgz);
/* 347 */         dto.setGrbl(grbl);
/* 348 */         dto.setXj1(xj1);
/* 349 */         dto.setGr1(gr1);
/* 350 */         dto.setXj2(xj2);
/* 351 */         dto.setGr2(gr2);
/* 352 */         if (dnnd != nd && !dnnd.equals(nd)) {
/* 353 */           dto.setXj3(xj3);
/* 354 */           dto.setGr3(gr3);
/*     */         } 
/* 356 */         dto.setBz(bz);
/* 357 */         aiLst.add(dto);
/*     */       } 
/*     */     }
/*     */     
/* 361 */     return aiLst;
/*     */   }
/*     */   public String save(InfomationTableDTO dto) throws Exception {
/* 364 */     HBSession sess = HBUtil.getHBSession();
/* 365 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "AC27");
/* 366 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + dto.getAac002() + "'").list();
/* 367 */     List<Ac02> ac02 = sess.createQuery("from Ac02 where aac001='" + ((Ac01)li_ac01.get(0)).getAac001() + "' and aae140='" + dto.getAae140() + "'").list();
/* 368 */     List<Ac20ac25> ac20 = sess.createQuery("from Ac20ac25 where aaz159=" + ((Ac02)ac02.get(0)).getAaz159()).list();
/* 369 */     Ac27 ac27 = new Ac27();
/* 370 */     CopyIgnoreProperty.copy(dto, ac27);
/* 371 */     ac27.setAaz308(aaz308);
/* 372 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 373 */     if (ac27.getAae160() == null || ac27.getAae160().equalsIgnoreCase("")) {
/* 374 */       ac27.setAae160("241");
/*     */     }
/* 376 */     ac27.setAaz159(((Ac02)ac02.get(0)).getAaz159());
/* 377 */     sess.save(ac27);
/* 378 */     for (int i = 0; i < dto.getIc91().size(); i++) {
/* 379 */       Ic56 ic56 = new Ic56();
/* 380 */       IC91 ic91 = dto.getIc91().get(i);
/* 381 */       ic91.setAaz002(dto.getAaz002());
/* 382 */       ic56.setEaz097(new Long(HBUtil.getSequence("SQ_EAZ097")));
/* 383 */       ic56.setAaz308(aaz308);
/* 384 */       ic56.setAae041(ic91.getAae041());
/* 385 */       ic56.setAae042(ic91.getAae042());
/* 386 */       ic56.setEac003(ic91.getAae202());
/* 387 */       ic56.setAae180(ic91.getAae180());
/* 388 */       ic56.setAaa027(ic91.getAab301());
/* 389 */       ic56.setAaa042(ic91.getAaa042());
/* 390 */       ic56.setAaa043(ic91.getAaa043());
/* 391 */       ic56.setAaa041(ic91.getAaa041());
/* 392 */       ic56.setEac021(ic91.getAae381());
/* 393 */       ic56.setEac022(ic91.getAae264());
/* 394 */       ic56.setEac023(ic91.getAae269());
/* 395 */       ic56.setEac024(ic91.getAae265());
/* 396 */       ic56.setEac027(ic91.getAae382());
/* 397 */       ic56.setEac028(ic91.getAae273());
/* 398 */       ic56.setAae001(ic91.getAae001());
/* 399 */       sess.save(ic56);
/* 400 */       sess.save(ic91);
/*     */     } 
/* 402 */     Ic03 ic03 = new Ic03();
/*     */     
/* 404 */     ic03.setAac001(((Ac01)li_ac01.get(0)).getAac001());
/* 405 */     List<IC89> ic89 = sess.createQuery("from IC89 where aac002='" + ((Ac01)li_ac01.get(0)).getAae135() + "' and aae270='" + dto.getAae270() + "'").list();
/* 406 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/* 407 */     ic03.setAaz159(((Ac02)ac02.get(0)).getAaz159());
/* 408 */     ic03.setAaz259(aaz259);
/* 409 */     ic03.setAaz308(aaz308);
/* 410 */     ic03.setEad001(Long.valueOf(0L));
/* 411 */     ic03.setEad137(Long.valueOf(0L));
/* 412 */     ic03.setEac071(dto.getEac071());
/* 413 */     ic03.setAac001(((Ac01)li_ac01.get(0)).getAac001());
/* 414 */     ic03.setAaz001(((Ac20ac25)ac20.get(0)).getAaz001());
/* 415 */     ic03.setAaz002(dto.getAaz002());
/* 416 */     ic03.setAac076(dto.getAac076());
/* 417 */     ic03.setAac077(dto.getAac077());
/* 418 */     ic03.setAac078(dto.getAac078());
/* 419 */     ic03.setAac079(dto.getAac079());
/* 420 */     ic03.setAac080(dto.getAac080());
/* 421 */     ic03.setEac073(dto.getEac073());
/* 422 */     ic03.setAae004(dto.getAae004());
/* 423 */     ic03.setAae033(dto.getAae031());
/* 424 */     ic03.setAae035(dto.getAae035());
/* 425 */     ic03.setAae036(DateFactory.tranDate(dto.getAae036()));
/* 426 */     ic03.setAae160(dto.getAae160());
/* 427 */     ic03.setAae200(dto.getAae201());
/* 428 */     if (dto.getAic079() != null) {
/* 429 */       ic03.setAae201(Long.valueOf(dto.getAae201().longValue() - dto.getAic079().longValue()));
/* 430 */       ic03.setAic079(dto.getAic079());
/* 431 */       ic03.setAic079(Long.valueOf(0L));
/*     */     } else {
/* 433 */       ic03.setAae201(dto.getAae201());
/* 434 */       ic03.setAic079(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 437 */     Long aaa = Long.valueOf(dto.getAae035().longValue() / 10000L);
/* 438 */     for (int j = 0; j < dto.getIc91().size(); j++) {
/* 439 */       if (aaa == ((IC91)dto.getIc91().get(j)).getAae001()) {
/* 440 */         ic03.setAae201(Long.valueOf(dto.getAae201().longValue() - ((IC91)dto.getIc91().get(j)).getAae202().longValue()));
/* 441 */         ic03.setAic079(((IC91)dto.getIc91().get(j)).getAae202());
/*     */       } 
/*     */ 
/*     */       
/* 445 */       sess.save(dto.getIc91().get(j));
/*     */     } 
/* 447 */     if (dto.getEac071().equals("3")) {
/* 448 */       ic03.setAic102(dto.getAic102());
/* 449 */       ic03.setAic334(dto.getAic084());
/*     */     } else {
/* 451 */       ic03.setAic102(Double.valueOf(dto.getAic102().doubleValue() - dto.getAic084().doubleValue()));
/* 452 */       ic03.setAic334(Double.valueOf(0.0D));
/*     */     } 
/* 454 */     ic03.setAic099(dto.getAic083());
/* 455 */     ic03.setAae011(dto.getAae011());
/* 456 */     ic03.setAae013(dto.getAae013());
/*     */     
/* 458 */     Long eac165 = null;
/* 459 */     if (dto.getAae473().equals("2")) { eac165 = Long.valueOf(1L); }
/* 460 */     else { eac165 = Long.valueOf(0L); }
/* 461 */      ic03.setEac165((String)eac165);
/* 462 */     ic03.setAae261(dto.getAic093());
/*     */     
/* 464 */     sess.save(ic03);
/* 465 */     IC90 ic90 = new IC90();
/* 466 */     CopyIgnoreProperty.copy(dto, ic90);
/* 467 */     sess.save(ic90);
/* 468 */     PrintManager.addBillPrint("JX01010129", "", "aaz002 " + dto.getAaz002(), true, 1);
/* 469 */     if ("2".equalsIgnoreCase(dto.getEac071())) {
/* 470 */       PrintManager.addBillPrint("JX04210001", "", "aaz002 " + dto.getAaz002(), true, 1);
/*     */       
/* 472 */       PrintManager.addBillPrint("JX04210015", "", "aaz002 " + dto.getAaz002() + " aac001 " + ((Ac01)li_ac01.get(0)).getAac001() + " eac165 " + eac165, true, 2);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 481 */       PrintManager.addBillPrint("JX04210008", "", "aaz002 " + dto.getAaz002() + " aac001 " + ((Ac01)li_ac01.get(0)).getAac001(), true, 1);
/* 482 */       PrintManager.addBillPrint("JX04210015", "", "aaz002 " + dto.getAaz002() + " aac001 " + ((Ac01)li_ac01.get(0)).getAac001() + " eac165 " + eac165, true, 2);
/*     */     } 
/*     */     
/* 485 */     return null;
/*     */   }
/*     */   public void audit() throws AppException {
/* 488 */     HBSession sess = HBUtil.getHBSession();
/* 489 */     Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/* 490 */     query.setLong("aaz308", this.aaz308.longValue());
/* 491 */     List<Ic03> ic03Lst = query.list();
/* 492 */     Ic03 ic03 = null;
/* 493 */     if (ic03Lst.size() > 0) {
/* 494 */       ic03 = ic03Lst.get(0);
/*     */     }
/* 496 */     if (ic03 != null) {
/* 497 */       SysCal sysCal = new SysCal();
/* 498 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 499 */       PersonPublicBS perBs = new PersonPublicBS();
/* 500 */       PersonPublicDTO perDto = perBs.findPersonInfo(ic03.getAac001());
/* 501 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(ic03.getAaz001());
/* 502 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/* 503 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/* 504 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, ic03.getAaz002());
/* 505 */       mp.setAaa121(ae02.getAaa121());
/* 506 */       mp.setAac001(ic03.getAac001());
/* 507 */       mp.setAae002(sysCal.getOpym());
/* 508 */       mp.setAae008(ic03.getAac080());
/* 509 */       mp.setAae009(ic03.getEac073());
/* 510 */       mp.setAae010(ic03.getAac078());
/* 511 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 512 */       mp.setAae145("21");
/* 513 */       mp.setAaz001(ic03.getAaz001());
/* 514 */       mp.setAaz002(ic03.getAaz002());
/* 515 */       mp.setEad031(Double.valueOf(ic03.getAic102().doubleValue()));
/*     */       
/* 517 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp = new AccountJsonObjectDTO.FinancePara(dto);
/* 518 */       if (ae02.getAaa121().equalsIgnoreCase("A20027") || ae02.getAaa121().equalsIgnoreCase("A20029")) {
/* 519 */         fp.setAaa157("100031");
/*     */       } else {
/* 521 */         fp.setAaa157("110033");
/*     */       } 
/* 523 */       fp.setEad018(Double.valueOf(ic03.getAic102().doubleValue()));
/* 524 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 525 */       fpLst.add(fp);
/* 526 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 527 */       bp.setAac003(perDto.getAac003());
/* 528 */       bp.setAab004(orgDto.getAab004());
/* 529 */       bp.setAaz159(ic03.getAaz159());
/* 530 */       bp.setAab001(orgDto.getAab001());
/* 531 */       bp.setEac001(perDto.getEac001());
/* 532 */       bp.setAab019(orgDto.getAab019());
/* 533 */       dto.setBillOfDocumentPara(bp);
/* 534 */       dto.setFinanceParaLst(fpLst);
/* 535 */       dto.setMainInfoPara(mp);
/* 536 */       String backMsg = OldAgeAccountInterfaceBS.OldAgeAccountCollectApply(dto);
/* 537 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 538 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 539 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 540 */         ic03.setEad001(ead001);
/* 541 */         sess.update(ic03);
/*     */       } else {
/* 543 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
/*     */       } 
/*     */     } 
/* 546 */     List<IC90> li_ic90 = sess.createQuery("from IC90 where aaz002=" + ic03.getAaz002()).list();
/* 547 */     List<IC91> li_ic91 = sess.createQuery("from IC91 where aaz341=" + ((IC90)li_ic90.get(0)).getAaz341()).list();
/* 548 */     SBPZ_IC90 ic90 = new SBPZ_IC90();
/* 549 */     CopyIgnoreProperty.copy(li_ic90.get(0), ic90);
/* 550 */     sess.save(ic90);
/* 551 */     IC90entity ic9 = new IC90entity();
/* 552 */     CopyIgnoreProperty.copy(ic90, ic9);
/* 553 */     ic9.setAae140(DateFactory.getAae140My(ic9.getAae140()));
/* 554 */     String baowen = "upFile;," + ic9.getAae140() + ";#" + ((IC90)li_ic90.get(0)).getLxhlx() + ";#" + DateFactory.getXuLieName(((IC90)li_ic90.get(0)).getLxhlx()) + ";#[HEAD]\n";
/* 555 */     HeadEntity he = new HeadEntity();
/* 556 */     he.setBaowenbanhao("02");
/* 557 */     he.setJilushu(li_ic91.size() + 1);
/* 558 */     he.setJiluzongshu(li_ic91.size() + 1);
/* 559 */     he.setGongneng(((IC90)li_ic90.get(0)).getLxhlx());
/* 560 */     PingBaoWenTi<HeadEntity> pingHead = new PingBaoWenTi();
/* 561 */     baowen = String.valueOf(baowen) + pingHead.ping(he, "|") + "\n" + "[IC90]\n";
/* 562 */     PingBaoWenTi<IC90entity> ping = new PingBaoWenTi();
/* 563 */     baowen = String.valueOf(baowen) + ping.ping(ic9, "|") + "\n[IC91]\n";
/* 564 */     for (int i = 0; i < li_ic91.size(); i++) {
/* 565 */       SBPZ_IC91 ic91 = new SBPZ_IC91();
/* 566 */       CopyIgnoreProperty.copy(li_ic91.get(i), ic91);
/* 567 */       sess.save(ic91);
/* 568 */       IC91entity ic = new IC91entity();
/* 569 */       CopyIgnoreProperty.copy(ic91, ic);
/* 570 */       PingBaoWenTi<IC91entity> p = new PingBaoWenTi();
/* 571 */       baowen = String.valueOf(baowen) + p.ping(ic, "|") + "\n";
/*     */     } 
/* 573 */     baowen = String.valueOf(baowen) + "[SITRBEND]";
/* 574 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/*     */     
/* 576 */     if (!tip.equals("鎴愬姛璋冪敤\n") && !tip.contains("鐩稿悓鑱旂郴鍑界紪鍙锋暟鎹凡瀛樺湪锛岄噸澶嶄笂浼犲墠璇峰厛鎾ら攢") && 
/* 577 */       !tip.contains("鐩稿悓娴佹按鍙锋暟鎹凡瀛樺湪"))
/*     */     {
/* 579 */       throw new AppException(tip);
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\InformationTableUpBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
