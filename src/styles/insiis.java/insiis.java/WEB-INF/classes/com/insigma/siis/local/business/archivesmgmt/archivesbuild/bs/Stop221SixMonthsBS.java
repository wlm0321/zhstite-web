/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.stop221sixmonths.Stop221SixMonthsDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Stop221SixMonthsBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Ac23DTO> findStopInfo(String aac001) throws AppException {
/*  41 */     StringBuffer sql = new StringBuffer();
/*  42 */     sql.append("select b.aaz308,b.aaz002,b.aac001,b.eac159,b.eac160,b.ead164,a.eac001,a.aae135,a.aac003,b.aae030  from ac01 a,ac23 b where b.ead164='0' and a.aac001=b.aac001 and b.eac171='1' and not exists (select 1 from ac20ac25 c where c.aac001=a.aac001 and c.aaz001=6406 and c.aae140='20' and c.aac031='1') ");
/*     */ 
/*     */     
/*  45 */     if (!aac001.equals("") && aac001 != null) {
/*  46 */       sql.append(" and a.aac001=" + Long.valueOf(aac001));
/*     */     }
/*  48 */     sql.append(" and b.aae030=" + (DateUtil.sysDateToNum().longValue() / 100L));
/*     */ 
/*     */     
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     CommonQueryBS query = new CommonQueryBS();
/*  53 */     query.setConnection(sess.connection());
/*  54 */     query.setQuerySQL(sql.toString());
/*  55 */     Vector<?> vector = query.query();
/*  56 */     Iterator<?> iterator = vector.iterator();
/*  57 */     List<Ac23DTO> ac23Lst = new ArrayList<Ac23DTO>();
/*  58 */     if (iterator.hasNext()) {
/*  59 */       while (iterator.hasNext()) {
/*  60 */         HashMap tmp = (HashMap)iterator.next();
/*  61 */         Ac23DTO dto = new Ac23DTO();
/*  62 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  63 */         ac23Lst.add(dto);
/*     */       } 
/*  65 */       return ac23Lst;
/*     */     } 
/*  67 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long nostopSave(String nostopInfo) throws AppException {
/*  72 */     JSONArray nostopList = JSONArray.fromObject(nostopInfo);
/*  73 */     Long aaz002 = Long.valueOf(HBUtil.getSequence("SQ_AAZ002"));
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  76 */     for (int i = 0; i < nostopList.size(); i++) {
/*  77 */       JSONObject jObj = nostopList.getJSONObject(i);
/*  78 */       boolean checked = jObj.getBoolean("check");
/*  79 */       if (checked) {
/*  80 */         String aac003 = jObj.getString("aac003");
/*  81 */         String aae135 = jObj.getString("aae135");
/*  82 */         StringBuffer sql = new StringBuffer();
/*  83 */         sql.append("select b from Ac01 a,Ac23 b where b.ead164='0' and a.aac001=b.aac001 and b.eac171='1'");
/*     */         
/*  85 */         sql.append(" and b.aae030=" + (DateUtil.sysDateToNum().longValue() / 100L));
/*     */         
/*  87 */         sql.append(" and a.aac003=trim('" + aac003 + "')");
/*  88 */         sql.append(" and a.aae135=trim('" + aae135 + "')");
/*  89 */         Query query = sess.createQuery(sql.toString());
/*  90 */         List<Ac23> list = query.list();
/*  91 */         if (list.size() >= 1) {
/*  92 */           for (Ac23 ac23 : list) {
/*  93 */             ac23.setEac171("2");
/*  94 */             ac23.setAaz002(aaz002);
/*  95 */             sess.update(ac23);
/*  96 */             sess.flush();
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(Stop221SixMonthsDTO dto) throws AppException {
/* 112 */     HBSession session = HBUtil.getHBSession();
/* 113 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 114 */     eventDto.setAaz002(dto.getAaz002());
/* 115 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 116 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 117 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*     */     
/* 119 */     List<Ac23DTO> list = dto.getList();
/* 120 */     for (int i = 0; i < list.size(); i++) {
/* 121 */       Long aaz308 = ((Ac23DTO)list.get(i)).getAaz308();
/* 122 */       Long aac001 = ((Ac23DTO)list.get(i)).getAac001();
/* 123 */       String eac160 = ((Ac23DTO)list.get(i)).getEac160();
/* 124 */       Ac23 ac23 = bs.findStopInfo(aaz308);
/* 125 */       ac23.setEad164("1");
/* 126 */       ac23.setAaz002(dto.getAaz002());
/* 127 */       ac23.setEac160(eac160);
/* 128 */       session.update(ac23);
/* 129 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(String.valueOf(DateUtil.addMonths(Integer.valueOf(ac23.getAae030().toString()).intValue(), 0)) + "01"));
/* 130 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*     */       
/* 132 */       String eac070 = "0";
/* 133 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 134 */       query_ac02.setLong("aac001", aac001.longValue());
/* 135 */       List<Ac02> ac02Lst = query_ac02.list();
/* 136 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 137 */         Ac02 ac02 = ac02Lst.get(0);
/* 138 */         eac070 = ac02.getEac070();
/*     */       } 
/* 140 */       if (eac160.equals("1")) {
/*     */         String akc021; try {
/* 142 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 143 */         } catch (Exception e) {
/* 144 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */         } 
/*     */ 
/*     */         
/* 148 */         sxbs.audit3(aac001, akc021);
/*     */       } 
/*     */     } 
/*     */     
/* 152 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\Stop221SixMonthsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
