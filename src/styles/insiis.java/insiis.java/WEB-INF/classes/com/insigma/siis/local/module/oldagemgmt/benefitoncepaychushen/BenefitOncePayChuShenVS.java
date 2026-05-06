/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepaychushen;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayVS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepaychushen.BenefitOncePayChuShenDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepaychushen.BenefitOncePayChuShenForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepaytown.BenefitOncePayTownVS;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BenefitOncePayChuShenVS
/*    */   extends VSSupport {
/*    */   public void save(BenefitOncePayChuShenForm form) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     List<BenefitOncePayChuShenDTO> dto = DateFactory.JsonOne(BenefitOncePayChuShenDTO.class, form.getBaocun(), null);
/* 20 */     for (int i = 0; i < dto.size(); i++) {
/* 21 */       if (form.getMokuai().equals("3") && Double.parseDouble(((BenefitOncePayChuShenDTO)dto.get(i)).getZfje()) >= 50000.0D) {
/* 22 */         (new BenefitOncePayVS()).audit(((BenefitOncePayChuShenDTO)dto.get(i)).getAaz002());
/* 23 */       } else if (form.getMokuai().equals("4") && Double.parseDouble(((BenefitOncePayChuShenDTO)dto.get(i)).getZfje()) >= 50000.0D) {
/* 24 */         (new BenefitOncePayTownVS()).audit(((BenefitOncePayChuShenDTO)dto.get(i)).getAaz002());
/*    */       }
/* 26 */       else if (Double.parseDouble(((BenefitOncePayChuShenDTO)dto.get(i)).getZfje()) > 50000.0D) {
/* 27 */         List<Operationaudit> op = sess.createQuery("from Operationaudit where opseno=" + ((BenefitOncePayChuShenDTO)dto.get(i)).getOpseno()).list();
/* 28 */         ((Operationaudit)op.get(0)).setAuflag("2");
/* 29 */         sess.update(op.get(0));
/*    */       } else {
/* 31 */         if (form.getMokuai().equals("1")) {
/* 32 */           (new BenefitOncePayVS()).audit(((BenefitOncePayChuShenDTO)dto.get(i)).getAaz002());
/*    */         }
/* 34 */         if (form.getMokuai().equals("2"))
/* 35 */           (new BenefitOncePayTownVS()).audit(((BenefitOncePayChuShenDTO)dto.get(i)).getAaz002()); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepaychushen\BenefitOncePayChuShenVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
