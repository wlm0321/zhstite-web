/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.PersonnelBlacklistBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medicalpauserestore.MedicalPauseRestoreDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.Timestamp;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicalPauseRestoreBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String checkOrgArrearsOrNot(Long aaz001) throws AppException {
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     Query query = sess.createQuery("from Ab10 a where a.aaz001=:aaz001 and a.aae140='20'");
/*  37 */     query.setLong("aaz001", aaz001.longValue());
/*  38 */     List<Ab10> list_ab10 = query.list();
/*  39 */     if (list_ab10.size() <= 0)
/*  40 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪鍖荤枟缂磋垂淇℃伅"); 
/*  41 */     Ab10 ab10 = list_ab10.get(0);
/*  42 */     return ab10.getAae078();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OrgPerInfoDTO> getAllPerson(Long aaz001) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     Query queryAc20 = sess.createQuery("select a.aaz157,a.aaz159,a.aac001,b.aac003,b.eac001,a.eac066,a.aae030,a.aac031 from Ac20 a, Ac01 b where a.aaz001=:aaz001 and a.aae140='20' and a.aac001=b.aac001");
/*     */     
/*  56 */     queryAc20.setLong("aaz001", aaz001.longValue());
/*  57 */     List<OrgPerInfoDTO> list = new ArrayList<OrgPerInfoDTO>();
/*  58 */     Iterator<?> iterator = queryAc20.iterate();
/*  59 */     Long aaz157 = null;
/*  60 */     Long aaz159 = null;
/*  61 */     Long aac001 = null;
/*  62 */     String aac003 = null;
/*  63 */     String eac001 = null;
/*  64 */     String eac066 = null;
/*  65 */     Long aae030 = null;
/*  66 */     String aac031 = null;
/*  67 */     if (iterator.hasNext()) {
/*  68 */       while (iterator.hasNext()) {
/*  69 */         Object[] obj = (Object[])iterator.next();
/*  70 */         aaz157 = (Long)obj[0];
/*  71 */         aaz159 = (Long)obj[1];
/*  72 */         aac001 = (Long)obj[2];
/*  73 */         aac003 = (String)obj[3];
/*  74 */         eac001 = (String)obj[4];
/*  75 */         eac066 = (String)obj[5];
/*  76 */         aae030 = (Long)obj[6];
/*  77 */         aac031 = (String)obj[7];
/*  78 */         OrgPerInfoDTO dto = new OrgPerInfoDTO();
/*  79 */         dto.setAaz157(aaz157);
/*  80 */         dto.setAaz159(aaz159);
/*  81 */         dto.setAac001(aac001);
/*  82 */         dto.setEac001(eac001);
/*  83 */         dto.setAac003(aac003);
/*  84 */         dto.setAae140("20");
/*  85 */         dto.setEac066(eac066);
/*  86 */         dto.setAae030(aae030);
/*  87 */         dto.setAac031(aac031);
/*  88 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  91 */       throw new AppException("鏈壘鍒颁汉鍛樹俊鎭紒");
/*     */     } 
/*  93 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedicalPauseRestoreDTO dto) throws AppException {
/* 102 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/* 103 */     String eaz028 = null;
/* 104 */     if (dto.getFlag().equalsIgnoreCase("1")) {
/* 105 */       eaz028 = "3";
/*     */     } else {
/* 107 */       eaz028 = "4";
/* 108 */     }  Timestamp eaz027 = new Timestamp(dto.getEaz027().getTime());
/* 109 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 110 */     Timestamp aae036 = new Timestamp(HBUtil.getSysdate().getTime());
/* 111 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/* 113 */       JSONObject jObj = jList.getJSONObject(i);
/* 114 */       Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 115 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 116 */       PersonnelBlacklistBS.addBlacklist(aac001, aaz159, "20", eaz028, eaz027, Long.valueOf(0L), Long.valueOf(0L), aae011, aae036);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\common\bs\MedicalPauseRestoreBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
