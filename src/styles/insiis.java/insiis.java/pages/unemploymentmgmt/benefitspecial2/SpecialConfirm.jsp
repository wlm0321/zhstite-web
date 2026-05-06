<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业其他补助支出</title>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/unemploymentmgmt/benefitspecial/SpecialConfirm.js"></script>
<script type="text/javascript" src="checkUnemploymentRegStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<script type="text/javascript" src="yth.js"></script>
<script type="text/javascript" >
    window.onload=function(){
    	var v_type='01';
    	var v_key="532101199805104420";
    	var v_name="张泽润";
    	
        alert(TZYTH.initializeFlow(v_type,v_key,v_name));
    	//alert(TZYTH.getYth());
    }
</script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitspecial2/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  

<odin:hidden property ="aac001"/>
<odin:hidden property ="ejc001"/>
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">	
<tr><td>		
		<odin:groupBox title="待遇核定信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			<odin:tabLayOut/>
			  	<tr>
		   			<odin:select property="ejc014" label="补助类型" required="true" codeType="ejc014" ></odin:select>
		   			<odin:numberEdit property="eac046" label="补助金额" required="true" />
		   	  	</tr>
		   		<tr>
		   			<odin:textEdit property="aae013" label="备注"  colspan="6" width="543"/>
		   		</tr>  			             
          	</table> 
      </odin:groupBox>     
	</td>
	</tr>
		<tr id="hide2" style="display: none;">
				<td><odin:groupBox title="支付方式信息">
					<table width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<td>
							<table cellpadding="0" cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="aae145" label="支付方式" codeType="aae145"
										required="true" onchange="aae145Change" value="21"/>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="bbb" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:textEdit property="eac014" label="收款人姓名"></odin:textEdit>
									<odin:textEdit property="eac015" label="收款人地址" />
									<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="ccc" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="eae021" label="与参保人关系" codeType="eae021"
										size="23" onchange="eae021Change" />
									<odin:textEdit property="aae133" label="领取人姓名" />
									<odin:textEdit property="aae136" label="证件号码" />
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="aaa" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:select property="aae008" label="发放银行" codeType="aae008"
										size="24" />
									<odin:textEdit property="aae010" label="银行帐号" />
									<td></td>
									<td></td>
								</tr>
							</table>
							</td>
						</tr>

						<tr>
							<td>
							<table id="ddd" style="display: none;" cellpadding="0"
								cellspacing="0" width="100%">
								<odin:tabLayOut />
								<tr>
									<odin:textEdit property="eaz049" label="开户银行" />
									<odin:textEdit property="aae009" label="开户名" />
									<td></td>
									<td></td>
								</tr>
							</table>
							</td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
		</table>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

