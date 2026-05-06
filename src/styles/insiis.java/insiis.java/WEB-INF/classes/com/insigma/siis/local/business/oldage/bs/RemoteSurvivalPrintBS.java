/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemoteSurvivalPrintSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca4;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class RemoteSurvivalPrintBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private RemoteSurvivalPrintSaveDTO remotesurvivalaccreditationSaveDTO;
/*     */   private List<RemoteSurvivalPrintItemDTO> items;
/*     */   
/*     */   public List<RemoteSurvivalPrintItemDTO> getItems() {
/*  30 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RemoteSurvivalPrintItemDTO> items) {
/*  34 */     this.items = items;
/*     */   }
/*     */   
/*     */   public RemoteSurvivalPrintSaveDTO getRemotesurvivalaccreditationSaveDTO() {
/*  38 */     return this.remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRemotesurvivalaccreditationSaveDTO(RemoteSurvivalPrintSaveDTO remotesurvivalaccreditationSaveDTO) {
/*  43 */     this.remotesurvivalaccreditationSaveDTO = remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */   
/*     */   public List<RemoteSurvivalPrintDTO> findOldageInfo(String aae001) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     CommonQueryBS query = new CommonQueryBS();
/*  49 */     query.setConnection(sess.connection());
/*  50 */     String eae003 = "10";
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     SysCal syscal = new SysCal();
/*     */     
/*  57 */     int temp_date = syscal.getPjym().intValue();
/*  58 */     StringBuffer sql = new StringBuffer("select (rownum) row1,a.* from( select  ac60.eab009,ac01.aac001,ac60.aaz159, ac01.aae135,ac01.eac001,ac60.aaz001,ac01.aac003,ac01.aac004,ac60.eae007,ab01.aab001,ae10.aab004  ,ac60.aae006,ac60.aae007   from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10 where ac60.aac001=ic10.aac001 and ac60.eae003=ic10.aae140  and ac01.aac001=ac60.aac001 and ac60.eab009 = '99'    and ac60.eae003 in  (10,16,13)   and ac60.aaz001=ab01.aaz001  and ac60.aaz001=ae10.aaz001 and ac01.aac001   not in (select lca5.aac001 from Lca4 lca4,Lca5 lca5   where lca4.aaz308=lca5.aaz308 and lca4.aae001=" + aae001 + " and lca4.eae003 in (10,16,13) ) order by ac01.eac001) a");
/*     */     
/*  60 */     System.out.println(sql.toString());
/*  61 */     query.setQuerySQL(sql.toString());
/*  62 */     Vector<?> vector = query.query();
/*  63 */     Iterator<?> iterator = vector.iterator();
/*  64 */     List<RemoteSurvivalPrintDTO> list1 = new ArrayList<RemoteSurvivalPrintDTO>();
/*  65 */     while (iterator.hasNext()) {
/*  66 */       HashMap tmp = (HashMap)iterator.next();
/*  67 */       RemoteSurvivalPrintDTO dto = new RemoteSurvivalPrintDTO();
/*  68 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  69 */       list1.add(dto);
/*     */     } 
/*  71 */     return list1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     Lca4 lca4 = new Lca4();
/*  88 */     CopyIgnoreProperty.copy(this.remotesurvivalaccreditationSaveDTO, lca4);
/*  89 */     sess.save(lca4);
/*     */     
/*  91 */     for (int i = 0; i < this.items.size(); i++) {
/*  92 */       Lca5 lca5 = new Lca5();
/*  93 */       Lca5Id id = new Lca5Id();
/*  94 */       id.setAac001(((RemoteSurvivalPrintItemDTO)this.items.get(i)).getAac001());
/*  95 */       id.setAaz308(this.remotesurvivalaccreditationSaveDTO.getAaz308());
/*     */       
/*  97 */       lca5.setAaz159(((RemoteSurvivalPrintItemDTO)this.items.get(i)).getAaz159());
/*  98 */       lca5.setAaz001(((RemoteSurvivalPrintItemDTO)this.items.get(i)).getAaz001());
/*  99 */       lca5.setId(id);
/* 100 */       sess.save(lca5);
/*     */     } 
/* 102 */     sess.flush();
/* 103 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RemoteSurvivalPrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
