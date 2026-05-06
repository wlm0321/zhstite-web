/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RemotesurvivalaccreditationSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca4;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RemotesurvivalaccreditationBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private RemotesurvivalaccreditationSaveDTO remotesurvivalaccreditationSaveDTO;
/*     */   private List<RemotesurvivalaccreditationItemDTO> items;
/*     */   
/*     */   public List<RemotesurvivalaccreditationItemDTO> getItems() {
/*  33 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RemotesurvivalaccreditationItemDTO> items) {
/*  37 */     this.items = items;
/*     */   }
/*     */   
/*     */   public RemotesurvivalaccreditationSaveDTO getRemotesurvivalaccreditationSaveDTO() {
/*  41 */     return this.remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRemotesurvivalaccreditationSaveDTO(RemotesurvivalaccreditationSaveDTO remotesurvivalaccreditationSaveDTO) {
/*  46 */     this.remotesurvivalaccreditationSaveDTO = remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */   
/*     */   public List<RemotesurvivalaccreditationDTO> findOldageInfo(String aae001, String eae003, String eab009, String eab030) throws AppException {
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     CommonQueryBS query = new CommonQueryBS();
/*  52 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/*  55 */     StringBuffer sql = new StringBuffer("select ac60.eab009,ac01.aac001,ac60.aaz159,ac01.aae135,ac01.eac001,ac60.aaz001,ac01.aac003,ac01.aac004,ac60.eae007,ab01.aab001,ae10.aab004 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,");
/*     */     
/*  57 */     if (eae003.equals("10") || eae003.equals("13") || eae003.equals("16")) {
/*  58 */       sql.append("Ic10 ic10 where ac60.aac001=ic10.aac001 and ac60.eae003=ic10.aae140 and ac01.aac001=ac60.aac001 and ac60.eab009='99' and");
/*  59 */     } else if (eae003.equals("90") || eae003.equals("91") || eae003.equals("92") || eae003.equals("93")) {
/*  60 */       sql.append(" Ac62 ac62 where ac60.aac001=ac62.aac001 and ac01.aac001=ac60.aac001 and ac60.eaz049 is not null and");
/*  61 */     } else if (eae003.equals("11")) {
/*  62 */       sql.append("Ic10 ic10 where ac60.aac001=ic10.aac001 and ac60.eae003=ic10.aae140 and ac01.aac001=ac60.aac001 and ac60.eaz049 is not null and");
/*     */     } 
/*     */     
/*  65 */     if (!eab009.equals("")) {
/*  66 */       sql.append("  ac60.eab009=" + eab009 + " and  ");
/*     */     }
/*  68 */     if (!eab030.equals("")) {
/*  69 */       sql.append("  ac60.eab030=" + eab030 + " and  ");
/*     */     }
/*     */     
/*  72 */     sql.append(" ac60.eae003='" + eae003 + "' and ac60.aaz001=ab01.aaz001 and ac60.aaz001=ae10.aaz001 and ac01.aac001 not in (select lca5.aac001 from Lca4 lca4,Lca5 lca5 where lca4.aaz308=lca5.aaz308 and lca4.aae001=" + aae001 + " and lca4.eae003='" + eae003 + "') order by ac01.eac001");
/*     */ 
/*     */     
/*  75 */     query.setQuerySQL(sql.toString());
/*  76 */     Vector<?> vector = query.query();
/*  77 */     Iterator<?> iterator = vector.iterator();
/*  78 */     List<RemotesurvivalaccreditationDTO> list1 = new ArrayList<RemotesurvivalaccreditationDTO>();
/*  79 */     while (iterator.hasNext()) {
/*  80 */       HashMap tmp = (HashMap)iterator.next();
/*  81 */       RemotesurvivalaccreditationDTO dto = new RemotesurvivalaccreditationDTO();
/*  82 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  83 */       list1.add(dto);
/*     */     } 
/*  85 */     return list1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     Lca4 lca4 = new Lca4();
/* 103 */     CopyIgnoreProperty.copy(this.remotesurvivalaccreditationSaveDTO, lca4);
/* 104 */     sess.save(lca4);
/*     */     
/* 106 */     for (int i = 0; i < this.items.size(); i++) {
/* 107 */       Lca5 lca5 = new Lca5();
/* 108 */       Lca5Id id = new Lca5Id();
/* 109 */       id.setAac001(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAac001());
/* 110 */       id.setAaz308(this.remotesurvivalaccreditationSaveDTO.getAaz308());
/* 111 */       lca5.setAaz159(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAaz159());
/* 112 */       lca5.setAaz001(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAaz001());
/* 113 */       lca5.setId(id);
/* 114 */       sess.save(lca5);
/*     */     } 
/* 116 */     sess.flush();
/* 117 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RemotesurvivalaccreditationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
