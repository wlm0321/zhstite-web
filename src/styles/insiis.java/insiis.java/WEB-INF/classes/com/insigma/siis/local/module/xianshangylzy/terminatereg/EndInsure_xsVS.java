/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.terminatereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsryend.CutInsureDTO;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsryend.EndInsureEventBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.xianshangylzy.terminatereg.ac01Dto1;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EndInsure_xsVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Ac02DTO> findPersonInsureInfoEnd(Long aac001) throws AppException {
/*  37 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  38 */     StringBuffer sql = new StringBuffer();
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     sql.append("select distinct a.* from Ac02 a where  a.aac008='1' and aae140 like '2%' and a.aac001=" + 
/*  41 */         aac001 + " order by a.aae140");
/*  42 */     CommonQueryBS query = new CommonQueryBS();
/*  43 */     query.setConnection(sess.connection());
/*  44 */     query.setQuerySQL(sql.toString());
/*  45 */     Vector<?> vector = query.query();
/*  46 */     Iterator<?> iterator = vector.iterator();
/*  47 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  48 */     if (iterator.hasNext()) {
/*  49 */       while (iterator.hasNext()) {
/*  50 */         HashMap tmp = (HashMap)iterator.next();
/*  51 */         Ac02DTO dto = new Ac02DTO();
/*  52 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  53 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  56 */       throw new AppException("娌℃湁姝ｅ父鍙備繚鐨勯櫓绉嶏紒");
/*     */     } 
/*  58 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ac01Dto1 qlsxcx(String aga001) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     String sql = "SELECT b.aac001,a.aaz308 FROM zy_7104 a,ac01 b where a.AAC002=b.aae135  and a.aaz308=(select max(aaz308) from zy_7104 WHERE aga001='" + aga001 + "')";
/*  66 */     CommonQueryBS query = new CommonQueryBS();
/*  67 */     query.setConnection(sess.connection());
/*  68 */     query.setQuerySQL(sql);
/*  69 */     Vector<?> vector = query.query();
/*  70 */     Iterator<?> iterator = vector.iterator();
/*  71 */     List<ac01Dto1> list = new ArrayList<ac01Dto1>();
/*  72 */     if (iterator.hasNext()) {
/*  73 */       while (iterator.hasNext()) {
/*  74 */         HashMap tmp = (HashMap)iterator.next();
/*  75 */         ac01Dto1 dto = new ac01Dto1();
/*  76 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  77 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  80 */       throw new AppException("娌℃湁姝ｅ父鍙備繚鐨勯櫓绉嶏紒");
/*     */     } 
/*  82 */     if (list.size() > 0) {
/*  83 */       return list.get(0);
/*     */     }
/*  85 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAlate(Long aac001) throws AppException {
/*  96 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  97 */     return bs.checkAlate(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJBInfo(Long aac001) throws AppException {
/* 108 */     EndInsureEventBS eventbs = new EndInsureEventBS();
/* 109 */     return eventbs.getJBInfo(aac001);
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
/*     */   public Long endSave(CutInsureDTO savedto) throws AppException {
/* 123 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 124 */     logDto.setAaa121("A20085");
/* 125 */     Long aaz002 = null;
/*     */     try {
/* 127 */       aaz002 = BusinessLogBS.initializeBusLog("A20089", "1");
/* 128 */     } catch (Exception e) {
/* 129 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 131 */     savedto.setAaz002(aaz002);
/* 132 */     EndInsureEventBS bs = new EndInsureEventBS();
/* 133 */     bs.save(savedto);
/* 134 */     AuditManager.addAudit(aaz002);
/* 135 */     return Long.valueOf(OpLogManager.getOpseno());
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 150 */     HBSession session = HBUtil.getHBSession();
/* 151 */     EndInsureEventBS eventbs = new EndInsureEventBS();
/* 152 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 153 */     query.setLong("aaz002", aaz002.longValue());
/* 154 */     List<Aa50> listAa50 = query.list();
/* 155 */     if (listAa50.size() <= 0) {
/* 156 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 158 */     for (int i = 0; i < listAa50.size(); i++) {
/* 159 */       Aa50 aa50 = listAa50.get(i);
/* 160 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 161 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 164 */     eventbs.audit(aaz002);
/* 165 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 166 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\terminatereg\EndInsure_xsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
