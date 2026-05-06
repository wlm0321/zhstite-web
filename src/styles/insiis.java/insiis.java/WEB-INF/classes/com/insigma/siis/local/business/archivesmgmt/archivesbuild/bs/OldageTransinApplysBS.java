/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class OldageTransinApplysBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> getPersonnelInsuranceInfo(Long aac001, String aac008) throws AppException {
/*  34 */     HBSession sess = HBUtil.getHBSession();
/*  35 */     SQLQuery query = sess.createSQLQuery("select  key,value from (select  a.aae140 key,b.aaa103 value,c.aac031 from Ac02 a,aa10 b,(select * from ac20ac25 where aac001 =:aac001) c where a.aae140=b.aaa102 and b.aaa100='AAE140' and a.aaz159=c.aaz159  and a.aac001=:aac001  and a.aac008=:aac008 and a.aae140 in ('10','11') group by a.aae140,b.aaa103,c.aac031) order by aac031");
/*     */ 
/*     */ 
/*     */     
/*  39 */     query.setLong("aac001", aac001.longValue());
/*  40 */     query.setString("aac008", aac008);
/*  41 */     Iterator<Object[]> ite = query.list().iterator();
/*  42 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/*  43 */     while (ite.hasNext()) {
/*  44 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  45 */       Object[] tmp = ite.next();
/*  46 */       dto.setKey(tmp[0].toString());
/*  47 */       dto.setValue(tmp[1].toString());
/*  48 */       list.add(dto);
/*     */     } 
/*  50 */     return list;
/*     */   }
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
/*     */   public List<ArchiveregDTO.ArchiveInsurePara> getInsuranceInfo(Long aac001, String aae140) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/*  68 */     ArchiveregDTO dto = new ArchiveregDTO();
/*  69 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140=:aae140 ");
/*  70 */     query_ac02.setLong("aac001", aac001.longValue());
/*  71 */     query_ac02.setString("aae140", aae140);
/*  72 */     List<Ac02> ac02Lst = query_ac02.list();
/*  73 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/*  74 */       for (int i = 0; i < ac02Lst.size(); i++) {
/*  75 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/*  76 */         CopyIgnoreProperty.copy(ac02Lst.get(i), p);
/*  77 */         insureLst.add(p);
/*     */       } 
/*  79 */       return insureLst;
/*     */     } 
/*  81 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonAae140(Long aac001) throws AppException {
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     Query query_ic03 = sess.createQuery("from Ic03 a where a.aac001=:aac001 and a.eac071 in ('0','1','4')");
/*  89 */     query_ic03.setLong("aac001", aac001.longValue());
/*  90 */     List<Ic03> ic03Lst = query_ic03.list();
/*  91 */     if (ic03Lst != null && !ic03Lst.isEmpty()) {
/*  92 */       return true;
/*     */     }
/*  94 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 100 */     OldageTransinApplyDTO outDTO = new OldageTransinApplyDTO();
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     SQLQuery queryIc04 = null;
/* 103 */     queryIc04 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac078 aac078,aac080 aac080,eac073  eac073 from ic04 where aaz266 = (select aaz266 from (select aaz266 from ic04 where aac079 = '" + 
/* 104 */         aac079 + "' and eac075 = '1' order by aaz266 desc) where rownum =1)");
/*     */     
/* 106 */     Object[] objIc04 = (Object[])queryIc04.uniqueResult();
/* 107 */     if (objIc04 != null) {
/* 108 */       if (objIc04[0] != null) {
/* 109 */         outDTO.setAac077(objIc04[0].toString());
/*     */       }
/* 111 */       if (objIc04[1] != null) {
/* 112 */         outDTO.setAac076(objIc04[1].toString());
/*     */       }
/* 114 */       if (objIc04[2] != null) {
/* 115 */         outDTO.setAac079(objIc04[2].toString());
/*     */       }
/* 117 */       if (objIc04[3] != null) {
/* 118 */         outDTO.setAae004(objIc04[3].toString());
/*     */       }
/*     */     } 
/* 121 */     return outDTO;
/*     */   }
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo1(String aac079s) throws AppException {
/* 125 */     OldageTransinApplyDTO outDTO = new OldageTransinApplyDTO();
/* 126 */     HBSession session = HBUtil.getHBSession();
/* 127 */     SQLQuery queryIc04 = null;
/* 128 */     String aac079 = aac079s.split(",")[0];
/* 129 */     String aaa121 = aac079s.split(",")[1];
/* 130 */     if (aaa121.equals("A20023")) {
/* 131 */       aaa121 = "2";
/*     */     } else {
/* 133 */       aaa121 = "1";
/*     */     } 
/* 135 */     queryIc04 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac078 aac078,aac080 aac080,eac073  eac073 from ic04 where eac075 = '" + 
/* 136 */         aaa121 + "' and aaz266 = (select aaz266 from (select aaz266 from ic04 where aac079 = '" + aac079 + "' and eac075 = '" + aaa121 + "' order by aaz266 desc) where rownum =1)");
/*     */     
/* 138 */     Object[] objIc04 = (Object[])queryIc04.uniqueResult();
/* 139 */     if (objIc04 != null) {
/* 140 */       if (objIc04[0] != null) {
/* 141 */         outDTO.setAac077(objIc04[0].toString());
/*     */       }
/* 143 */       if (objIc04[1] != null) {
/* 144 */         outDTO.setAac076(objIc04[1].toString());
/*     */       }
/* 146 */       if (objIc04[2] != null) {
/* 147 */         outDTO.setAac079(objIc04[2].toString());
/*     */       }
/* 149 */       if (objIc04[3] != null) {
/* 150 */         outDTO.setAae004(objIc04[3].toString());
/*     */       }
/* 152 */       if (objIc04[4] != null) {
/* 153 */         outDTO.setAac078(objIc04[4].toString());
/*     */       }
/* 155 */       if (objIc04[5] != null) {
/* 156 */         outDTO.setAac080(objIc04[5].toString());
/*     */       }
/* 158 */       if (objIc04[6] != null) {
/* 159 */         outDTO.setEac073(objIc04[6].toString());
/*     */       }
/*     */     } 
/* 162 */     List<Object> li = session.createSQLQuery("select aae007 from ic04fb where eac075 = '" + aaa121 + "' and  xh=(select max(xh) from ic04fb where eac075 = '" + aaa121 + "' and aac079='" + 
/* 163 */         aac079 + "')").list();
/* 164 */     outDTO.setAae007(li.get(0).toString());
/* 165 */     return outDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveSIInfo(OldageTransinApplyDTO dto) throws AppException {
/* 170 */     HBSession sess = HBUtil.getHBSession();
/* 171 */     Query query_ic04 = sess.createQuery("from Ic04 a where a.aac079=" + dto.getAac079() + " and a.eac075 = '1' order by a.aaz266 desc ");
/* 172 */     List<Ic04> ic04Lst = query_ic04.list();
/* 173 */     if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 174 */       Ic04 ic04 = new Ic04();
/* 175 */       ic04 = ic04Lst.get(0);
/*     */       
/* 177 */       ic04.setAac076(dto.getAac076());
/* 178 */       ic04.setAac077(dto.getAac077());
/* 179 */       ic04.setAac078(dto.getAac078());
/* 180 */       ic04.setAac079(dto.getAac079());
/* 181 */       ic04.setAac080(dto.getAac080());
/* 182 */       ic04.setAae004(dto.getAae004());
/* 183 */       ic04.setEac071(dto.getEac071());
/* 184 */       ic04.setEac073(dto.getEac073());
/* 185 */       ic04.setEac075("1");
/* 186 */       sess.update(ic04);
/*     */     } else {
/* 188 */       Ic04 ic04 = new Ic04();
/* 189 */       ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 190 */       ic04.setAac076(dto.getAac076());
/* 191 */       ic04.setAac077(dto.getAac077());
/* 192 */       ic04.setAac078(dto.getAac078());
/* 193 */       ic04.setAac079(dto.getAac079());
/* 194 */       ic04.setAac080(dto.getAac080());
/* 195 */       ic04.setAae004(dto.getAae004());
/* 196 */       ic04.setEac071(dto.getEac071());
/* 197 */       ic04.setEac073(dto.getEac073());
/* 198 */       ic04.setEac075("1");
/* 199 */       sess.save(ic04);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OldageTransinApplysBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
