/*    */ package WEB.com.insigma.siis.local.business.communitymgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.communitymgmt.bs.CommunityTransDTO;
/*    */ import com.insigma.siis.local.business.communitymgmt.entity.Ac99;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class CommunityTransoutApplyEventBS
/*    */   implements IEvent
/*    */ {
/*    */   private CommunityTransDTO dto;
/*    */   private Ac99 ac99;
/*    */   
/*    */   public void audit() throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155 in ('EAB009','EAZ076')");
/* 25 */     query_ac10.setLong("aac001", this.ac99.getAac001().longValue());
/* 26 */     List<Ac10> ac10Lst = query_ac10.list();
/* 27 */     for (int i = 0; i < ac10Lst.size(); i++) {
/* 28 */       Ac10 ac101 = ac10Lst.get(i);
/* 29 */       sess.delete(ac101);
/*    */     } 
/* 31 */     Ac10 ac10 = new Ac10();
/* 32 */     ac10.setAac001(this.ac99.getAac001());
/* 33 */     ac10.setAac155("EAB009");
/* 34 */     ac10.setAac156(this.ac99.getEab009());
/* 35 */     ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 36 */     sess.save(ac10);
/* 37 */     ac10 = new Ac10();
/* 38 */     ac10.setAac001(this.ac99.getAac001());
/* 39 */     ac10.setAac155("EAZ076");
/* 40 */     ac10.setAac156(this.ac99.getEaz076());
/* 41 */     ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 42 */     sess.save(ac10);
/*    */   }
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 47 */     Query query_ac99 = HBUtil.getHBSession().createQuery(
/* 48 */         "from Ac99 a where a.aaz308=:aaz308");
/* 49 */     query_ac99.setLong("aaz308", aaz308.longValue());
/* 50 */     this.ac99 = (Ac99)query_ac99.uniqueResult();
/*    */   }
/*    */   public Object save() throws AppException {
/*    */     Long aaz308;
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 56 */     eventDto.setAaz002(this.dto.getAaz002());
/* 57 */     eventDto.setAaz309("AC99");
/*    */ 
/*    */     
/*    */     try {
/* 61 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 62 */     } catch (Exception e) {
/* 63 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*    */     } 
/* 65 */     Ac99 ac99 = new Ac99();
/* 66 */     ac99.setAaz308(aaz308);
/* 67 */     ac99.setAac001(this.dto.getAac001());
/* 68 */     ac99.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 69 */     ac99.setAae013(this.dto.getAae013());
/* 70 */     ac99.setAae035(this.dto.getAae035());
/* 71 */     ac99.setAae036(HBUtil.getSysdate());
/* 72 */     ac99.setEab009(this.dto.getEab009());
/* 73 */     ac99.setEaz076(this.dto.getEaz076());
/* 74 */     sess.save(ac99);
/*    */     
/* 76 */     return null;
/*    */   }
/*    */   
/*    */   public CommunityTransDTO getDto() {
/* 80 */     return this.dto;
/*    */   }
/*    */   
/*    */   public void setDto(CommunityTransDTO dto) {
/* 84 */     this.dto = dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\communitymgmt\bs\CommunityTransoutApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
