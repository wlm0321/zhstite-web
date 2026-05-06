<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>计划生育手术费报销</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Fertility.js"></script>
<script type="text/javascript" src="checkAreadyConfirmStub.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="retrieveOweStub.js"></script>
<script type="text/javascript" src="selectBenefitStub.js"></script>
<script type="text/javascript" src="loadMaternityBenefitFlagStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>

</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="calBenefit"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected ="doSelect"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="calBenefit" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="com/insigma/siis/local/module/maternitymgmt/fertility/SaveAction.do?method=save" method="post">
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aaz002"/>
<odin:groupBox title="生育手术费信息">			
<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
    <tr>
    	<tags:BasicCorpInfoSimple selectSuccess="doChange4"/> 
		<odin:select property="aaz313" label="单位预算性质" codeType = "tcq001" ></odin:select>
  	</tr>
  	<tr> <odin:dateEdit property="amc020" label="发生日期" required="true" onchange="checkConCollect(this)" />	</tr>
	<tr>
 	    <odin:select property="akb020" codeType="akb020" required="true" hideTrigger="true" colspan="4"  minChars="2"  
 	    url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true"
 	     tpl="odin.showValueAndFilterCodeFtl"  onchange="getInfo1" size="73" label="医疗机构"/>
 	     <odin:numberEdit property="eac046" label="待遇总额" readonly="true"/>
	</tr>
	<tr>
		<odin:textEdit property="aae013" label="备注" colspan="4" width="265"></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label = "支付方式" codeType="aae145" required ="true"  onchange="aae145Change"/>
		   						<td>
		   							<odin:button handler="getBankAccount" text="获取绑定账号"></odin:button>
		   						</td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021" label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
<table>
	<tr>
		<td width="100%" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
	
</table>

<odin:gridSelectColJs name="amc029" codeType="AMC029" ></odin:gridSelectColJs>

<odin:editgrid property="benefitList1" applyTo="grid1" title="计划生育手术费标准" width="780" height="300" autoFill="false">
<odin:gridDataModel>
  	<odin:gridDataCol name="amc029" />   
  	<odin:gridDataCol name="beneft" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
	<odin:gridColumn  header="selectall" gridName="benefitList1" dataIndex="check" editor="checkbox" edited="true" width="50"/>
  	<odin:gridColumn  header="手术名称"  width ="260"  dataIndex="amc029" editor="select" codeType="amc029"/>
  	<odin:gridColumn  header="手术费用"  width ="150" dataIndex="benefit" isLast="true" editor="number" edited="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>	
</odin:editgrid>
</odin:form>     	   	
</odin:base>
</body>
</html>


