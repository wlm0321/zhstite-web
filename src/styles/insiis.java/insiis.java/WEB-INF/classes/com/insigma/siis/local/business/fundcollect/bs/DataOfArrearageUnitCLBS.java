/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.entity.Kk06;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DataOfArrearageUnitDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DataOfArrearageUnitCLBS
/*     */ {
/*     */   public List<DataOfArrearageUnitDTO> getOrgPerson(String aaz001, String aae100) throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     CommonQueryBS query = new CommonQueryBS();
/*  48 */     query.setConnection(sess.connection());
/*     */     
/*  50 */     String sql = " Select b.AAB001 ,c.AAB004 ,b.aab030,b.aaz001,a.aae035,a.aae140,a.swcjsj, a.dyclbj,a.dyclsj,a.aae160,a.aae100,a.prseno,a.aae036  from kk06 a, ab01 b,ae10 c where  a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 ";
/*     */ 
/*     */ 
/*     */     
/*  54 */     if (aaz001 != null && !aaz001.equals("")) {
/*  55 */       sql = String.valueOf(sql) + " and a.aaz001 = " + aaz001;
/*     */     }
/*  57 */     if (aae100 != null && !aae100.equals("")) {
/*  58 */       sql = String.valueOf(sql) + " and a.aae100 = '" + aae100 + "' ";
/*     */     }
/*     */     
/*  61 */     query.setQuerySQL(sql);
/*  62 */     Vector<?> vector = query.query();
/*  63 */     Iterator<?> iterator = vector.iterator();
/*  64 */     List<DataOfArrearageUnitDTO> dtolist = null;
/*  65 */     if (iterator.hasNext()) {
/*     */       
/*  67 */       dtolist = new ArrayList<DataOfArrearageUnitDTO>();
/*  68 */       while (iterator.hasNext()) {
/*     */         
/*  70 */         HashMap tmp = (HashMap)iterator.next();
/*  71 */         DataOfArrearageUnitDTO dto = new DataOfArrearageUnitDTO();
/*  72 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  73 */         dtolist.add(dto);
/*     */       } 
/*     */     } 
/*  76 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DataOfArrearageUnitDTO dto) throws AppException {
/*  85 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */     try {
/*  87 */       dto.setAaz308(bs.getAaz308(dto.getAaz002(), "CAudit"));
/*  88 */     } catch (Exception e) {
/*  89 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  91 */     List<DataOfArrearageUnitDTO> dtolist = new ArrayList<DataOfArrearageUnitDTO>();
/*  92 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  93 */     HBSession session = HBUtil.getHBSession();
/*  94 */     Query kk06query = session.createQuery("from Kk06 a where  prseno =:prseno ");
/*  95 */     Date date = HBUtil.getSysdate();
/*  96 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  98 */       JSONObject jObj = jList.getJSONObject(i);
/*  99 */       boolean checked = jObj.getBoolean("check");
/* 100 */       if (checked) {
/*     */         
/* 102 */         DataOfArrearageUnitDTO doaudto = new DataOfArrearageUnitDTO();
/*     */         try {
/* 104 */           doaudto.setAaz308(bs.getAaz308(dto.getAaz002(), "KK06"));
/* 105 */         } catch (Exception e) {
/* 106 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */         } 
/* 108 */         kk06query.setString("prseno", jObj.getString("prseno"));
/* 109 */         List<Kk06> kk06List = kk06query.list();
/* 110 */         CopyEventBeanExtends.copy(kk06List.get(0), doaudto);
/* 111 */         if (jObj.getString("aae100") == null || jObj.getString("aae100").equals("")) {
/* 112 */           throw new AppException(String.valueOf(jObj.getString("aab004")) + "鍗曚綅璇ユ潯璁板綍涓婇潰鐨勬湁鏁堟爣蹇椾笉鑳戒负绌?");
/*     */         }
/* 114 */         doaudto.setPrseno(Long.valueOf(Long.parseLong(jObj.getString("prseno"))));
/* 115 */         doaudto.setAae036(jObj.getString("aae036"));
/* 116 */         doaudto.setAae100(jObj.getString("aae100"));
/* 117 */         checkDataOfArrearageUnit(doaudto);
/* 118 */         dtolist.add(doaudto);
/*     */       } 
/*     */     } 
/* 121 */     saveToCommonaudit(dto);
/* 122 */     savePersonChangedInfo(dtolist);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToCommonaudit(DataOfArrearageUnitDTO dto) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     dto.setGrid1Data(null);
/* 132 */     JSONObject jObj = JSONObject.fromObject(dto);
/* 133 */     CommonAudit audit = new CommonAudit();
/* 134 */     audit.setAaz308(dto.getAaz308());
/* 135 */     audit.setAac001(null);
/* 136 */     audit.setJsonchan(jObj.toString());
/* 137 */     sess.save(audit);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkDataOfArrearageUnit(DataOfArrearageUnitDTO dto) throws AppException {
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     if (dto.getAae100().equals("1") && 
/* 149 */       dto.getAae036() != null && !dto.getAae036().equals("")) {
/* 150 */       String aae036 = dto.getAae036();
/* 151 */       String aae035 = dto.getAae035();
/* 152 */       if (Long.parseLong(aae036) < Long.parseLong(aae035)) {
/* 153 */         throw new AppException(String.valueOf(dto.getAab004()) + "鍗曚綅璇ユ潯璁板綍涓婇潰鐨勬仮澶嶆椂闂翠笉鑳芥棭浜庢殏鍋滄椂闂?");
/*     */       }
/* 155 */       SQLQuery sQLQuery = sess.createSQLQuery("select * from kk06 where aae100 ='1' and (:aae036 between aae035 and aae036 ) and aaz001 = :aaz001 ");
/* 156 */       sQLQuery.setParameter("aaz001", dto.getAaz001());
/* 157 */       sQLQuery.setParameter("aae036", dto.getAae036());
/* 158 */       List<Kk06> kk06List = sQLQuery.list();
/* 159 */       if (kk06List.size() > 0) {
/* 160 */         throw new AppException(String.valueOf(dto.getAab004()) + "鍗曚綅璇ユ潯璁板綍涓婇潰鐨勬仮澶嶆椂闂村湪绯荤粺涓凡瀛樺湪!");
/*     */       }
/*     */     } 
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
/*     */   public void savePersonChangedInfo(List<DataOfArrearageUnitDTO> newlist) throws AppException {
/* 174 */     HBSession sess = HBUtil.getHBSession();
/* 175 */     for (int i = 0; i < newlist.size(); i++) {
/*     */       
/* 177 */       DataOfArrearageUnitDTO newdto = newlist.get(i);
/* 178 */       Kk06 kk06 = new Kk06();
/* 179 */       CopyEventBeanExtends.copy(newdto, kk06);
/* 180 */       sess.createSQLQuery("update kk06 set aae100='" + kk06.getAae100() + "',aae036 =:aae036  " + 
/* 181 */           "   where prseno = " + newdto.getPrseno()).setParameter("aae036", kk06.getAae036()).executeUpdate();
/* 182 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DataOfArrearageUnitCLBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
