/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ public class OrgArchiveQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public OrgArchiveQueryDTO getOrgPersonChangeInfo(Long aaz001, String flag) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     String aae002 = (new SysCal()).getOpym().toString();
/*  36 */     CommonQueryBS query = new CommonQueryBS();
/*     */ 
/*     */     
/*  39 */     OrgArchiveQueryDTO dto = new OrgArchiveQueryDTO();
/*  40 */     if (flag.equalsIgnoreCase("count")) {
/*  41 */       query.setConnection(sess.connection());
/*     */       
/*  43 */       query.setQuerySQL("select count(distinct c.aac001) as addperson from ac20ac25 c where c.aaz001=" + 
/*  44 */           aaz001 + 
/*  45 */           " and exists(select 1 from ac22 d,ae02 e,aa50 a where d.aaz159=c.aaz159 and d.aaz157=c.aaz157" + 
/*  46 */           " and d.aaz308=a.aaz308 and a.aaz002=e.aaz002 and e.aae002='" + aae002 + "')");
/*     */       
/*  48 */       Vector<?> vector = query.query();
/*  49 */       Iterator<?> iterator = vector.iterator();
/*  50 */       dto.getClass(); OrgArchiveQueryDTO.OrgPersonChangePara p = new OrgArchiveQueryDTO.OrgPersonChangePara(dto);
/*  51 */       if (iterator.hasNext()) {
/*     */         
/*  53 */         HashMap tmp = (HashMap)iterator.next();
/*  54 */         p.setAddPerson((String)tmp.get("addperson"));
/*     */       } 
/*     */       
/*  57 */       query.setQuerySQL("select count(distinct c.aac001) as addallperson from ac20ac25 c where c.aaz001=" + 
/*  58 */           aaz001 + 
/*  59 */           " and exists(select 1 from ac22 d,ae02 e,aa50 a where d.aaz159=c.aaz159 and d.aaz157=c.aaz157" + 
/*  60 */           "  and d.aaz308=a.aaz308 and a.aaz002=e.aaz002 and e.aae002<'" + aae002 + "')");
/*     */       
/*  62 */       Vector<?> vector2 = query.query();
/*  63 */       Iterator<?> iterator2 = vector2.iterator();
/*  64 */       if (iterator2.hasNext()) {
/*     */         
/*  66 */         HashMap tmp = (HashMap)iterator2.next();
/*  67 */         p.setAddAllPerson((String)tmp.get("addallperson"));
/*     */       } 
/*     */       
/*  70 */       query.setQuerySQL("select nvl(js,0)+nvl(ztx,0) as reduceallperson from(select count(distinct v.aac001) js from v_ac20 v,aa50 a,ae02 e,ac05 d where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.aac031='3' and v.aaz001=" + 
/*     */           
/*  72 */           aaz001 + " and d.aaz308(+)=v.Aaz308 " + 
/*  73 */           "and ((e.aaa121 in ('A20007','A20085','I10014','A20053','K10054','I10009','A40004') and e.aae002<" + aae002 + ") " + 
/*  74 */           "or (e.aaa121='J10001' and d.aae035<" + aae002 + ")))t, " + 
/*  75 */           "(select count(distinct v.aac001) ztx from v_ac02 v,aa50 a,ae02 e,ac20ac25 c " + 
/*  76 */           "where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=c.Aaz159 and c.aaz001=" + aaz001 + " and e.aae002<" + aae002 + " " + 
/*  77 */           "and e.aaa121='A20083' and v.eac070='1')t1");
/*  78 */       Vector<?> vector3 = query.query();
/*  79 */       Iterator<?> iterator3 = vector3.iterator();
/*  80 */       if (iterator3.hasNext()) {
/*     */         
/*  82 */         HashMap tmp = (HashMap)iterator3.next();
/*  83 */         p.setReduceAllPerson((String)tmp.get("reduceallperson"));
/*     */       } 
/*     */       
/*  86 */       query.setQuerySQL("select nvl(js,0)+nvl(ztx,0) as reduceperson from(select count(distinct v.aac001) js from v_ac20 v,aa50 a,ae02 e,ac05 d where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.aac031='3' and v.aaz001=" + 
/*     */           
/*  88 */           aaz001 + " and d.aaz308(+)=v.Aaz308 " + 
/*  89 */           "and ((e.aaa121 in ('A20007','A20085','I10014','A20053','K10054','I10009','A40004') and e.aae002=" + aae002 + ") " + 
/*  90 */           "or (e.aaa121='J10001' and d.aae035=" + aae002 + ")))t, " + 
/*  91 */           "(select count(distinct v.aac001) ztx from v_ac02 v,aa50 a,ae02 e,ac20ac25 c " + 
/*  92 */           "where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=c.Aaz159 and c.aaz001=" + aaz001 + " and e.aae002=" + aae002 + " " + 
/*  93 */           "and e.aaa121='A20083' and v.eac070='1')t1");
/*  94 */       Vector<?> vector4 = query.query();
/*  95 */       Iterator<?> iterator4 = vector4.iterator();
/*  96 */       if (iterator4.hasNext()) {
/*     */         
/*  98 */         HashMap tmp = (HashMap)iterator4.next();
/*  99 */         p.setReducePerson((String)tmp.get("reduceperson"));
/*     */       } 
/*     */       
/* 102 */       query.setQuerySQL("select count(distinct v.aac001) as switchperson from v_ac02 v,aa50 a,ae02 e,ac20ac25 b where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=b.Aaz159 and b.aaz001=" + 
/* 103 */           aaz001 + " and e.aae002=" + aae002 + " " + 
/* 104 */           "and e.aaa121='A20083' and v.eac070='1'");
/* 105 */       Vector<?> vector5 = query.query();
/* 106 */       Iterator<?> iterator5 = vector5.iterator();
/* 107 */       if (iterator5.hasNext()) {
/*     */         
/* 109 */         HashMap tmp = (HashMap)iterator5.next();
/* 110 */         p.setSwitchPerson((String)tmp.get("switchperson"));
/*     */       } 
/*     */       
/* 113 */       query.setQuerySQL("select nvl(count(distinct c.aac001),0) as addInjury from ac20ac25 c where c.aaz001=" + 
/* 114 */           aaz001 + 
/* 115 */           " and exists(select 1 from ac22 d,ae02 e,aa50 a where d.aaz159=c.aaz159 and d.aaz157=c.aaz157" + 
/* 116 */           " and d.aaz308=a.aaz308 and a.aaz002=e.aaz002  and e.aae002='" + aae002 + "') and c.aaz289=3004");
/* 117 */       Vector<?> vector6 = query.query();
/* 118 */       Iterator<?> iterator6 = vector6.iterator();
/* 119 */       if (iterator6.hasNext()) {
/*     */         
/* 121 */         HashMap tmp = (HashMap)iterator6.next();
/* 122 */         p.setAddInjury((String)tmp.get("addinjury"));
/*     */       } 
/*     */       
/* 125 */       query.setQuerySQL("select nvl(js,0)+nvl(ztx,0) as reduceInjury from(select count(distinct v.aac001) js from v_ac20 v,aa50 a,ae02 e,ac05 d where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.aac031='3' and v.aaz001=" + 
/*     */           
/* 127 */           aaz001 + " and d.aaz308(+)=v.Aaz308 " + 
/* 128 */           "and v.aaz289=3004 and v.aae140='30' and ((e.aaa121 in ('A20007','A20085','I10014','A20053','K10054','I10009','A40004') and e.aae002=" + aae002 + ") " + 
/* 129 */           "or (e.aaa121='J10001' and d.aae035=" + aae002 + ")))t, " + 
/* 130 */           "(select count(distinct v.aac001) ztx from v_ac02 v,aa50 a,ae02 e,ac20ac25 c " + 
/* 131 */           "where v.Aaz308=a.aaz308 and a.aaz002=e.aaz002 and v.Aaz159=c.Aaz159 and c.aaz001=" + aaz001 + " and e.aae002=" + aae002 + " " + 
/* 132 */           "and e.aaa121='A20083' and c.aaz289=3004 and c.aae140='30' and v.eac070='1')t1");
/* 133 */       Vector<?> vector7 = query.query();
/* 134 */       Iterator<?> iterator7 = vector7.iterator();
/* 135 */       if (iterator7.hasNext()) {
/*     */         
/* 137 */         HashMap tmp = (HashMap)iterator7.next();
/* 138 */         p.setReduceInjury((String)tmp.get("reduceinjury"));
/*     */       } 
/* 140 */       dto.setOrgPersonChangePara(p);
/*     */     } 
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
/* 185 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgArchiveQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
