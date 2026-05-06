/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.common.bs.AuditMenuInfoBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea08;
/*     */ import java.io.IOException;
/*     */ import java.util.List;
/*     */ import javax.servlet.jsp.JspException;
/*     */ import javax.servlet.jsp.JspWriter;
/*     */ import javax.servlet.jsp.tagext.TagSupport;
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
/*     */ public class AuditTreeMenuTag
/*     */   extends TagSupport
/*     */ {
/*     */   private String menuData;
/*     */   
/*     */   public String getMenuData() {
/*  29 */     return this.menuData;
/*     */   }
/*     */   
/*     */   public void setMenuData(String menuData) {
/*  33 */     this.menuData = menuData;
/*     */   }
/*     */   
/*     */   public int doStartTag() throws JspException {
/*  37 */     JspWriter jspwriter = this.pageContext.getOut();
/*     */ 
/*     */     
/*     */     try {
/*  41 */       StringBuffer menuBuffer = new StringBuffer();
/*  42 */       Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/*  43 */       String param1 = sysfun.getParam1();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  51 */       AuditMenuInfoBS query = new AuditMenuInfoBS();
/*  52 */       List<Ea08> list_1 = query.QueryInfo("S000000", param1);
/*  53 */       String leaf = "false";
/*  54 */       int i = 0;
/*  55 */       int j = 0;
/*  56 */       int h = 0;
/*  57 */       int l = 0;
/*  58 */       for (i = 0; i < list_1.size(); i++) {
/*  59 */         if (((Ea08)list_1.get(i)).getType().equals("1")) {
/*  60 */           leaf = "false";
/*     */         } else {
/*  62 */           leaf = "true";
/*     */         } 
/*  64 */         menuBuffer.append("var n" + i + "=menuroot.appendChild(new Ext.tree.TreeNode({text:'" + ((Ea08)list_1.get(i)).getTitle() + "',id:'" + ((Ea08)list_1.get(i)).getFunctionid() + "',href:'javascript:loadPage(n" + i + ",null)',leaf:" + leaf + "}));");
/*  65 */         if (leaf.equals("false")) {
/*     */           
/*  67 */           List<Ea08> list_2 = query.QueryInfo(((Ea08)list_1.get(i)).getFunctionid(), param1);
/*  68 */           for (j = 0; j < list_2.size(); j++) {
/*  69 */             if (((Ea08)list_2.get(j)).getType().equals("1")) {
/*  70 */               leaf = "false";
/*     */             } else {
/*  72 */               leaf = "true";
/*     */             } 
/*  74 */             menuBuffer.append("var n" + i + j + "=n" + i + ".appendChild(new Ext.tree.TreeNode({text:'" + ((Ea08)list_2.get(j)).getTitle() + "',id:'" + ((Ea08)list_2.get(j)).getFunctionid() + "',href:'javascript:loadPage(n" + i + j + ",null)',leaf:" + leaf + "}));");
/*  75 */             if (leaf.equals("false")) {
/*     */               
/*  77 */               List<Ea08> list_3 = query.QueryInfo(((Ea08)list_2.get(j)).getFunctionid(), param1);
/*  78 */               for (h = 0; h < list_3.size(); h++) {
/*  79 */                 if (((Ea08)list_3.get(h)).getType().equals("1")) {
/*  80 */                   leaf = "false";
/*     */                 } else {
/*  82 */                   leaf = "true";
/*     */                 } 
/*  84 */                 menuBuffer.append("var n" + i + j + h + "=n" + i + j + ".appendChild(new Ext.tree.TreeNode({text:'" + ((Ea08)list_3.get(h)).getTitle() + "',id:'" + ((Ea08)list_3.get(h)).getFunctionid() + "',href:'javascript:loadPage(n" + i + j + h + ",null)',leaf:" + leaf + "}));");
/*     */                 
/*  86 */                 if (leaf.equals("false")) {
/*     */                   
/*  88 */                   List<Ea08> list_4 = query.QueryInfo(((Ea08)list_3.get(h)).getFunctionid(), param1);
/*  89 */                   for (l = 0; l < list_4.size(); l++) {
/*  90 */                     if (((Ea08)list_4.get(l)).getType().equals("1")) {
/*  91 */                       leaf = "false";
/*     */                     } else {
/*  93 */                       leaf = "true";
/*     */                     } 
/*  95 */                     menuBuffer.append("var n" + i + j + h + l + "=n" + i + j + h + ".appendChild(new Ext.tree.TreeNode({text:'" + ((Ea08)list_4.get(l)).getTitle() + "',id:'" + ((Ea08)list_4.get(l)).getFunctionid() + "',href:'javascript:loadPage(n" + i + j + h + l + ",null)',leaf:" + leaf + "}));");
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 109 */       this.menuData = menuBuffer.toString();
/* 110 */       StringBuffer sb = new StringBuffer();
/* 111 */       sb.append("<script type=\"text/javascript\">\n");
/* 112 */       sb.append("var tree = new Ext.tree.TreePanel({\tel:'mainmenu',animate:true,autoScroll:true,enableDD:false,containerScroll: true,rootVisible:false });");
/*     */       
/* 114 */       sb.append("\tvar menuroot = new Ext.tree.TreeNode({text: '鍔熻兘鑿滃崟',draggable:false, id:'menuroot'});tree.setRootNode(menuroot)\n;");
/* 115 */       sb.append(this.menuData);
/*     */ 
/*     */       
/* 118 */       sb.append("\nExt.onReady(function(){ tree.render(); });");
/* 119 */       sb.append("</script>");
/* 120 */       jspwriter.print(sb.toString());
/* 121 */     } catch (IOException ioexception) {
/* 122 */       ioexception.printStackTrace();
/*     */     } 
/* 124 */     return 0;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\AuditTreeMenuTag.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
