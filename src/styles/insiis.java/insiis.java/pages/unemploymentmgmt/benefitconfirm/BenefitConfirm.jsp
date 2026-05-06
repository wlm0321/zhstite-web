<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇核定</title>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/pages/unemploymentmgmt/benefitconfirm/BenefitConfirm.js"></script>
<script type="text/javascript" src="checkUnemploymentRegStub.js"></script>
<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
<script type="text/javascript" src="calcUnemploymentBenefit1Stub.js"></script>
<script type="text/javascript" src="calcUnemploymentCheckStub.js"></script>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

		<br>
		<table>
			<tr>
				<td height="8"></td>
			</tr>
		</table>
		<tags:BasicEmpInfo onPersonSelected="doSelect" />
			<odin:form
		action="/com/insigma/siis/local/module/unemploymentmgmt/benefitconfirm/SaveAction.do?method=save"
		method="post">
		
		<tags:ShortcutKey />
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="计算((<U>C</U>))" handler="compute" iconCls="iconToolBarBtnCompute" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>

		<odin:hidden property="aac001" />
		<odin:hidden property="aac004" />
		<odin:hidden property="aac003" />
		<odin:hidden property="aae135" />
		<odin:hidden property="aac006" />
		<odin:hidden property="retireYM" />
		<odin:hidden property="eje002" />
		<table border="0" align="center" width="100%" cellpadding="0"
			cellspacing="0">
			<tr>
				<td><odin:groupBox title="待遇核定信息">
					<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:numberEdit property="ejc006" label="农民工缴费月数" required="true" readonly="true" />
							<odin:numberEdit property="ajc092" label="城镇工缴费月数" required="true" readonly="true" />
							<odin:numberEdit property="ajc059" label="剩余享受月数" required="true" onchange="ajc059Cchange()"/>
						</tr>
						<tr>
							<odin:textEdit property="ajc151" label="核定失业金" required="true" width="160" readonly="true"/> 				  
				 			<odin:textEdit property="ajc076" label="核定医疗补助金" required="true" width="160" readonly="true"/>
							<odin:textEdit property="aaa111" label="本次核定月数" required="true" readonly="true" />
						</tr>
						<tr>
							<odin:dateEdit property="eae007" format="Ym" label="领取开始年月" onchange="eae007Change()"/>
							<odin:dateEdit property="eae008" format="Ym" label="领取终止年月" onchange="eae008Change()"/>
							<odin:textEdit property="ajc097" label="总计享受月数" required="true" readonly="true" />
						</tr>
						<tr>
							<odin:textEdit property="aae005" label="联系电话"  />
							<odin:textEdit property="aae007" label="邮编"  />
							<odin:textEdit property="aae006" label="联系地址" />
						</tr>
						<tr>
							<odin:select property="eab036" label="所属镇/街道" codeType="EAB036" readonly="true"/>
							<odin:select property="eab037" label="所属社区" codeType="EAB037" readonly="true"/>
							<odin:textEdit property="ejc001" label="失业证号" readonly="true" />
						</tr>
						<tr>
							<odin:textEdit property="aae013" label="备注" colspan="4" width="410" />
							<odin:numberEdit property="eac046" label="一次性支付金额" required="true" readonly="true" />
						</tr>
						<tr>
							<odin:textEdit property="ejc017" label="领款地址"  colspan="4" width="410"/>
							<td></td><td><odin:checkbox property="flag" label="是否一次性支付" onclick="flagOncheck()"/></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			
			<tr id="aaa" style="display: none;">
				<td><odin:groupBox title="支付方式信息">
					<table width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="aae145" label="支付方式" codeType="aae145" required="true"/>
							<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
							<odin:textEdit property="aae010" label="银行帐号" />		
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			
		</table>
	</odin:form>
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl />

