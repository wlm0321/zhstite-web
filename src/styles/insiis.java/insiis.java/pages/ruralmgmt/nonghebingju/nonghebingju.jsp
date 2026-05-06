<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/insurereg/getErz001Stub.js"></script>
<script type="text/javascript" src="nonghebingju.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/personInfoSearchByNameStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/benefitconfirm/SaveAction.do?method=save" method="post">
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

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="农保信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>		   		
				<tr> 
		    		<odin:dateEdit property="aic162" label="退休时间" required="true"/>
		    		<odin:dateEdit property="eae007" label="待遇开始年月" format="Ym" required="true" readonly="false" />
		   			<odin:textEdit property="enc110" label="老农保编号" readonly="true" />		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="nfylj" label="年份养老基金"></odin:textEdit>
		    		<odin:numberEdit property="eac062" label="补发月数" readonly="true" />
					<odin:numberEdit property="eac063" label="补发金额" readonly="true" />			   	
			   </tr>
			   <tr>
		   			<odin:numberEdit property="zsnf" label="折算年份" readonly="true" decimalPrecision="1" />
		    		<odin:numberEdit property="zsje" label="折算金额" readonly="true" />
					<odin:numberEdit property="zsbz" label="折算标准" readonly="true" />			   	
			   </tr>
			   <tr>
			   		

			   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>		
	<td>
	   <odin:groupBox title="居保信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr> 
		    		<odin:dateEdit property="aic162b" label="退休时间" required="true" />
		    		<odin:dateEdit property="eae007b" label="待遇开始年月" format="Ym" required="true" readonly="true"  />   			
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="eic009b" label="退休工资" readonly="true" decimalPrecision="1" />
		    		<odin:numberEdit property="eac062b" label="补发月数" readonly="true" />
					<odin:numberEdit property="eac063b" label="补发金额" readonly="true" />			   	
			   </tr>
			   <tr>
					<odin:hidden property="aac001"/><!-- 人员ID -->
					<odin:hidden property="aac003"/>
					<odin:hidden property="aae135"/>
					<odin:hidden property="eac001"/>		   	
			   </tr>
		   </table>
		</odin:groupBox>
		
	</td>	   
</tr>
</table>

<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid2"></div>
		</td>			
	</tr>
</table>	

<odin:editgrid property="list1" applyTo="grid1" counting="true"  title="农保待遇" width="785" height="300" autoFill="false">
	<odin:gridDataModel>
  		<odin:gridDataCol name="aaa036" /> 
  		<odin:gridDataCol name="aaa037" />
  		<odin:gridDataCol name="aae019" />   
  		<odin:gridDataCol name="aae041" />
  		<odin:gridDataCol name="aae042" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
  		<odin:gridColumn  header="项目代码"  dataIndex="aaa036" width="50"/>
  		<odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  		<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="250"/>
  		<odin:gridColumn  header="开始时间" dataIndex="aae041" width="150"/>
  		<odin:gridColumn  header="结束时间" dataIndex="aae042" width="150" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]
    	}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="list2" applyTo="grid2" counting="true"  title="居保待遇" width="785" height="300" autoFill="false">
	<odin:gridDataModel>
  		<odin:gridDataCol name="aaa036" /> 
  		<odin:gridDataCol name="aaa037" />
  		<odin:gridDataCol name="aae019" />   
  		<odin:gridDataCol name="aae041" />
  		<odin:gridDataCol name="aae042" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
  		<odin:gridColumn  header="项目代码"  dataIndex="aaa036" width="50"/>
  		<odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  		<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="250"/>
  		<odin:gridColumn  header="开始时间" dataIndex="aae041" width="150"/>
  		<odin:gridColumn  header="结束时间" dataIndex="aae042" width="150" isLast="true"/>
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
<tags:SysCalControl/>

