/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.transfer.bs.InfomationTableDTO;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC89;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC90;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC91;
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
/*     */ public class InformationTableDownBS
/*     */ {
/*     */   public InfomationTableDTO getInfo(String aae135, String aae270) throws AppException {
/*  35 */     String hql = "from IC90 where aab301<>'330499' and lxhlx2 is not null and ";
/*  36 */     if (aae135 != null && !aae135.equals("") && !aae135.equals("undefined")) {
/*  37 */       hql = String.valueOf(hql) + "aac002='" + aae135 + "' ";
/*     */     }
/*     */     
/*  40 */     if (aae270 != null && !aae270.equals("") && !aae270.equals("undefined"))
/*  41 */       if (hql.equals("from IC90 where aab301<>'330499' and lxhlx2 is not null and "))
/*  42 */       { hql = String.valueOf(hql) + " aae270='" + aae270 + "' "; }
/*  43 */       else { hql = String.valueOf(hql) + " and aae270='" + aae270 + "' "; }
/*     */        
/*  45 */     if (hql.equals("from IC90 where lxhlx2 is not null and ")) throw new AppException("璇疯緭鍏ヤ汉鍛樺拰鑱旂郴鍑界紪鍙?); 
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     List<IC90> li_ic90 = sess.createQuery(hql).list();
/*  48 */     if (li_ic90.size() == 0) throw new AppException("璇蜂笅杞借浜哄憳鐨勪俊鎭〃"); 
/*  49 */     if (li_ic90.size() > 1) throw new AppException("璇峰～鍐欒浜哄憳鐨勬纭仈绯诲嚱缂栧彿锛屽鏋滃凡缁忓～鍐欒繃姝ｇ‘鑱旂郴鍑界紪鍙疯鑱旂郴绠＄悊鍛?); 
/*  50 */     List<IC91> li_ic91 = sess.createQuery("from IC91 where aaz341='" + ((IC90)li_ic90.get(0)).getAaz341() + "'").list();
/*  51 */     List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aae135='" + ((IC90)li_ic90.get(0)).getAac002() + "'").list();
/*  52 */     List<Ac02> li_ac02 = sess.createQuery("from Ac02 where aac001=" + ((Ac01)li_ac01.get(0)).getAac001() + " and aac008='1' and aae140='10'").list();
/*  53 */     InfomationTableDTO dto = new InfomationTableDTO();
/*  54 */     List<IC89> li_ic89 = sess.createQuery("from IC89 where aac002='" + aae135 + "' and aae270='" + aae270 + "'").list();
/*  55 */     CopyIgnoreProperty.copy(li_ic89.get(0), dto);
/*  56 */     CopyIgnoreProperty.copy(li_ic90.get(0), dto);
/*  57 */     if (li_ac02.size() > 0) { dto.setAaz159(((Ac02)li_ac02.get(0)).getAaz159()); }
/*  58 */     else { throw new AppException("璇ヤ汉鍛樻湭鍦ㄦ湰鍦板弬鍔犱紒涓氬吇鑰?); }
/*  59 */      if (li_ac01.size() > 0) {
/*  60 */       dto.setAac001((String)((Ac01)li_ac01.get(0)).getAac001());
/*     */     }
/*  62 */     dto.setIc91(li_ic91);
/*  63 */     return dto;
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
/*     */   public List<KeyAndValueDTO<String, String>> getPersonnelInsuranceInfo(Long aac001, String aac008) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     SQLQuery query = sess.createSQLQuery("select  key,value from (select  a.aae140 key,b.aaa103 value,c.aac031 from Ac02 a,aa10 b,(select * from ac20ac25 where aac001 =:aac001) c where a.aae140=b.aaa102 and b.aaa100='AAE140' and a.aaz159=c.aaz159  and a.aac001=:aac001  and a.aac008=:aac008 and a.aae140 in ('10','11') group by a.aae140,b.aaa103,c.aac031) order by aac031");
/*     */ 
/*     */ 
/*     */     
/*  81 */     query.setLong("aac001", aac001.longValue());
/*  82 */     query.setString("aac008", aac008);
/*  83 */     Iterator<Object[]> ite = query.list().iterator();
/*  84 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/*  85 */     while (ite.hasNext()) {
/*  86 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  87 */       Object[] tmp = ite.next();
/*  88 */       dto.setKey(tmp[0].toString());
/*  89 */       dto.setValue(tmp[1].toString());
/*  90 */       list.add(dto);
/*     */     } 
/*  92 */     return list;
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
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     List<ArchiveregDTO.ArchiveInsurePara> insureLst = new ArrayList<ArchiveregDTO.ArchiveInsurePara>();
/* 110 */     ArchiveregDTO dto = new ArchiveregDTO();
/* 111 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140=:aae140 ");
/* 112 */     query_ac02.setLong("aac001", aac001.longValue());
/* 113 */     query_ac02.setString("aae140", aae140);
/* 114 */     List<Ac02> ac02Lst = query_ac02.list();
/* 115 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 116 */       for (int i = 0; i < ac02Lst.size(); i++) {
/* 117 */         dto.getClass(); ArchiveregDTO.ArchiveInsurePara p = new ArchiveregDTO.ArchiveInsurePara(dto);
/* 118 */         CopyIgnoreProperty.copy(ac02Lst.get(i), p);
/* 119 */         insureLst.add(p);
/*     */       } 
/* 121 */       return insureLst;
/*     */     } 
/* 123 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonAae140(Long aac001) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     Query query_ic03 = sess.createQuery("from Ic03 a where a.aac001=:aac001 and a.eac071 in ('0','1','4')");
/* 131 */     query_ic03.setLong("aac001", aac001.longValue());
/* 132 */     List<Ic03> ic03Lst = query_ic03.list();
/* 133 */     if (ic03Lst != null && !ic03Lst.isEmpty()) {
/* 134 */       return true;
/*     */     }
/* 136 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public OldageTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 142 */     OldageTransinApplyDTO outDTO = new OldageTransinApplyDTO();
/* 143 */     HBSession session = HBUtil.getHBSession();
/* 144 */     SQLQuery queryIc04 = null;
/* 145 */     queryIc04 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004 from ic04 where aaz266 = (select aaz266 from (select aaz266 from ic04 where aac079 = '" + 
/* 146 */         aac079 + "' and eac075 = '1' order by aaz266 desc) where rownum =1)");
/*     */     
/* 148 */     Object[] objIc04 = (Object[])queryIc04.uniqueResult();
/* 149 */     if (objIc04 != null) {
/* 150 */       if (objIc04[0] != null) {
/* 151 */         outDTO.setAac077(objIc04[0].toString());
/*     */       }
/* 153 */       if (objIc04[1] != null) {
/* 154 */         outDTO.setAac076(objIc04[1].toString());
/*     */       }
/* 156 */       if (objIc04[2] != null) {
/* 157 */         outDTO.setAac079(objIc04[2].toString());
/*     */       }
/* 159 */       if (objIc04[3] != null) {
/* 160 */         outDTO.setAae004(objIc04[3].toString());
/*     */       }
/*     */     } 
/* 163 */     return outDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveSIInfo(OldageTransinApplyDTO dto) throws AppException {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     Query query_ic04 = sess.createQuery("from Ic04 a where a.aac079=" + dto.getAac079() + " and a.eac075 = '1' order by a.aaz266 desc ");
/* 170 */     List<Ic04> ic04Lst = query_ic04.list();
/* 171 */     if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 172 */       Ic04 ic04 = new Ic04();
/* 173 */       ic04 = ic04Lst.get(0);
/*     */       
/* 175 */       ic04.setAac076(dto.getAac076());
/* 176 */       ic04.setAac077(dto.getAac077());
/* 177 */       ic04.setAac078(dto.getAac078());
/* 178 */       ic04.setAac079(dto.getAac079());
/* 179 */       ic04.setAac080(dto.getAac080());
/* 180 */       ic04.setAae004(dto.getAae004());
/* 181 */       ic04.setEac071(dto.getEac071());
/* 182 */       ic04.setEac073(dto.getEac073());
/* 183 */       ic04.setEac075("1");
/* 184 */       sess.update(ic04);
/*     */     } else {
/* 186 */       Ic04 ic04 = new Ic04();
/* 187 */       ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 188 */       ic04.setAac076(dto.getAac076());
/* 189 */       ic04.setAac077(dto.getAac077());
/* 190 */       ic04.setAac078(dto.getAac078());
/* 191 */       ic04.setAac079(dto.getAac079());
/* 192 */       ic04.setAac080(dto.getAac080());
/* 193 */       ic04.setAae004(dto.getAae004());
/* 194 */       ic04.setEac071(dto.getEac071());
/* 195 */       ic04.setEac073(dto.getEac073());
/* 196 */       ic04.setEac075("1");
/* 197 */       sess.save(ic04);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\InformationTableDownBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
