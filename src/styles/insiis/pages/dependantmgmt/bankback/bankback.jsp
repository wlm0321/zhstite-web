<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银行退回</title>
<odin:head/>

<script type="text/javascript" src="bankback.js"></script>

<script type="text/javascript" src="loadPayInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/bankback/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="待遇信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
							<tr> 
					    		<odin:textEdit property="aab001" label="单位编码"  readonly="true"  />
					    		<odin:textEdit property="aab004" label="单位名称" readonly="true"  width="200"/>
					   			<odin:numberEdit property="eae007" label="待遇开始时间" readonly="true"   />
					   		</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<table width="98%" align="center">


	<odin:hidden property="saveData"/>	  

  <tr>
	<td>
<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 					
					<odin:gridSelectColJs name="eaz999" codeType="EAZ999" ></odin:gridSelectColJs> 
					
					
					<odin:editgrid property="list" title="历史支付信息（冲回月份打勾）" sm="row" rowDbClick="doDbClick"   beforeedit="doReady" 
						width="778" height="810" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
							<odin:gridDataCol name="check" />
  							<odin:gridDataCol name="eaz047" />
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eae003" />
  							<odin:gridDataCol name="eac064" />
  							<odin:gridDataCol name="eac046" />
 							<odin:gridDataCol name="aae145" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" />
  							<odin:gridDataCol name="eaz999" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="" dataIndex="eae003" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80"  hidden="true"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150" />
						  	<odin:gridColumn  header="收支方式" dataIndex="eaz999"  isLast="true" codeType="EAZ999" editor="select"  edited="false" width="80" />
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
			 					'data':[]	
							}
						</odin:gridJsonData>
					</odin:editgrid>
				</td>
			</tr>
		</table>		   
	</td>
</tr>
</odin:form>
</table>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

