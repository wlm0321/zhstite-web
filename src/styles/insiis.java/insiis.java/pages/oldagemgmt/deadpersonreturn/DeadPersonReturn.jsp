<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="DeadPersonReturn.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老终止一次性支付退回</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/deadpersonreturn/SaveAction.do?method=save" method="post">
	

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>

<table width="98%" align="center">
 <tr>
    <td>
     <odin:groupBox title="退休信息">
		<table   align="center" width="100%"  cellpadding="0" cellspacing="0"   border="0">
		<odin:tabLayOut/>
				<tr>
					     <tags:BasicCorpInfoSimple  dispWidth="230"/>
			   </tr>
		   	<tr> 
	   			<odin:select property="aic161" label="离退休类别"  codeType="aic161" readonly="true"></odin:select>
     			<odin:dateEdit property="aic162" label="退休时间"  readonly="true"/> 
     			<odin:dateEdit property="eae007" label="享受开始年月" format="Ym"   readonly="true"/>   
   			</tr>
		</table>
     </odin:groupBox>     
   </td>
  </tr>
</table>


<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 
					<odin:editgrid property="list" title="支付信息" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
							<odin:gridDataCol name="check" />
  							<odin:gridDataCol name="eaz047" />
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eac064" />
  							<odin:gridDataCol name="eac046" />
 							<odin:gridDataCol name="aae145" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridRowNumColumn width="30"/>
							<odin:gridColumn header="selectall" gridName="list" width="30" dataIndex="check" editor="checkbox"   edited="true"/>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
								'totalCount':0,
			 					'data':[]	
							}
						</odin:gridJsonData>
					</odin:editgrid>
				</td>
			</tr>
		</table>


<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz159s"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->

<script>
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

