<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基本医疗延缴申请</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="delaypaymentJBYL.js"></script>
<script type="text/javascript" src="getAaz001JBYLAac001Stub.js"></script>
<script type="text/javascript" src="cheakyibaoStub.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="checkztStub.js"></script>
<script type="text/javascript" src="getMedicareMonthStub.js"></script>
<script type="text/javascript" src="gettxsjStub.js"></script>


</head>
<body >
<odin:base>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/delaypaymentJBYL/SaveAction.do?method=save" method="post">
	<odin:groupBox title="延缴内容">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
		
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo"  dispWidth="520"/>
		   </tr>
		 </table>
		 <table width="100%" >
		   <table>
		   <tr>
				<td colspan="2"><table><tr>
	   				<odin:dateEdit property="AIC162" label="养老退休年月"  required="true"  format="Ym" readonly="true"/>
	   			</tr></table></td>
				<td colspan="2"><table><tr>
	   				<odin:textEdit property="EKC002" label="医保已核定年限" required="true" width="58"  readonly="true"/>
	   				<td style="font:12px">月</td>
	   			</tr></table></td>
	   				
			</tr>
			<tr>
				<odin:dateEdit property="txsj" label="在职转退休时间"  format="Ym"  readonly="true"/>
				<odin:dateEdit property="aae030" label="延缴开始时间" required="true" format="Ym"  readonly="true"/>
				<td colspan="2"><odin:checkbox property="check" label="参保时间从当月开始" onclick="clickdq()"/></td>
			</tr>
		   <tr>
				<odin:select property="aic004" label="是否参加延缴" required="true" codeType="AIC004" onchange="changeaic004()" editor="false"/>
				<odin:textEdit property="aic003" label="应补缴月数" required="true"  />
				<odin:dateEdit property="aic005" label="医保延缴年月" required="true" format="Ym" onchange="changeTime()" />
			</tr>
			</table>
	    </table>
    </odin:groupBox>

	<odin:hidden property="aac001"/>
	<odin:hidden property="eac001"/>
	<odin:hidden property="aac003"/>
	<odin:hidden property="aac004"/>
	<odin:hidden property="month"/>

</odin:form>
</odin:base>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
   		odin.setSelectValue("aic004",'1');
   		
   }
   );
</script>
</html>
<tags:SysCalControl/>
<tags:SysParam />

