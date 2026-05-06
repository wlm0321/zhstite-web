/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.terminatereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CutInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CutInsureEventjgbBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.dxinterface.DxInterfaceBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac02DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.insigma.siis.local.util.ThreeParameter;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CutInsurejgbVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ThreeParameter<Long, String, String> checkac20(Long aac001, String aae140) throws AppException {
/*  42 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  43 */     KeyAndValueDTO<Long, String> dto = bs.checkac20(aac001, aae140);
/*  44 */     ThreeParameter<Long, String, String> threedto = new ThreeParameter();
/*  45 */     threedto.setKey(dto.getKey());
/*  46 */     threedto.setValue(dto.getValue());
/*  47 */     threedto.setMsg(aae140);
/*  48 */     return threedto;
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
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(Long aac001) throws AppException {
/*  60 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  61 */     return bs.getUnitsInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkPersonCut(Long aac001, Long aaz001) throws AppException {
/*  68 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  69 */     boolean flag = bs.checkybinsure(aac001, aaz001);
/*  70 */     return flag;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20> findPersonInsureInfojgb(Long aac001, Long aaz001) throws AppException {
/*  80 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*     */     
/*  82 */     List<Ac20> list = bs.findInsureInfojgb(aac001, aaz001);
/*  83 */     if (list != null && !list.isEmpty()) {
/*  84 */       return list;
/*     */     }
/*  86 */     throw new AppException("璇ヤ汉鍛樻病鏈夎鍑忓皯鐨勯櫓绉?);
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
/*     */   public boolean checkAac001(Long aac001, Long aaz001) throws AppException {
/* 100 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 101 */     SysCal syscal = new SysCal();
/* 102 */     Long aaz002 = syscal.getOpym();
/* 103 */     return bs.checkAac001(aac001, aaz001, aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String findAab001(Long aaz001) throws AppException {
/* 114 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 115 */     Ab01 ab01 = bs.checkaaz001(aaz001);
/* 116 */     return ab01.getAab001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/* 126 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 127 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac43> checkac43(Long aac001, Long begintime, Long endtime, String aae140, Long aaz001) throws AppException {
/* 137 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 138 */     return bs.checkac43(aac001, begintime, endtime, aae140, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac02DTO> yltxcheck(Long aac001) throws AppException {
/* 148 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 149 */     return bs.yltxcheck(aac001);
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
/*     */   public Long savejgb(CutInsureDTO savedto) throws AppException {
/* 162 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 163 */     logDto.setAaa121("A20007");
/* 164 */     Long aaz002 = null;
/*     */     try {
/* 166 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 167 */     } catch (Exception e) {
/* 168 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 170 */     savedto.setAaz002(aaz002);
/* 171 */     CutInsureEventBS bs = new CutInsureEventBS();
/* 172 */     bs.save(savedto);
/*     */     
/* 174 */     if (savedto.getAaz001().equals("1169") || savedto.getAaz001().equals("3689") || savedto.getAaz001().equals("246852") || savedto.getAaz001().equals("246853")) {
/* 175 */       PrintManager.addBillPrint("JX20800883", "", "AAZ002 " + aaz002, true, 1);
/*     */     }
/* 177 */     AuditManager.addAudit(aaz002);
/* 178 */     return aaz002;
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
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     CutInsureEventjgbBS eventbs = new CutInsureEventjgbBS();
/* 195 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 196 */     query.setLong("aaz002", aaz002.longValue());
/* 197 */     List<Aa50> listAa50 = query.list();
/* 198 */     if (listAa50.size() <= 0) {
/* 199 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 201 */     for (int i = 0; i < listAa50.size(); i++) {
/* 202 */       Aa50 aa50 = listAa50.get(i);
/* 203 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 204 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 206 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 207 */         eventbs.load2(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 210 */     eventbs.audit(aaz002);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     try {
/* 217 */       DxInterfaceBS.pltbdx_server(aaz002);
/* 218 */     } catch (Exception e) {
/*     */       
/* 220 */       throw new AppException("浜哄憳鍙傚姞淇濊皟鐢ㄧ煭鎭帴鍙ｅけ璐?);
/*     */     } 
/* 222 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\terminatereg\CutInsurejgbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
