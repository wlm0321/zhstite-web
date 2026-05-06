<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇批量调整</title>
<odin:head/>

<script type="text/javascript" src="BenefitBatchAdjust.js"></script>
<script type="text/javascript" src="loadAllBenefitItemStub.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<script type="text/javascript" src="searchPersonInfoDependStub.js"></script>
<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true"  fn="doQuery"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitbatchadjust/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="下载模板"  handler="otpExcel" />
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="doQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="导入(<U>C</U>)" handler="input" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="调整参数设定">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>
		   			<td colspan="6"><table><tr>						
					<tags:BasicCorpInfoSimple dispWidth="515"  required="true"  selectSuccess="doSelect"  /> 							 		 
					</tr></table></td>
				</tr>
				<tr>			   			
		   			<odin:select property="eae003" label="待遇类别" required="true" codeType="eae003"   />
		   			<odin:textIconEdit property="aaa036" label="待遇项目代码" required="true" iconClick="openBenefitQuery" onchange="aaa036Change()" />	   			
		   			<odin:textEdit property="aaa037" label="待遇项目名称" />
		   		</tr>
		   		<tr>
		   			<odin:dateEdit property="aae041" label="开始年月" format="Ym" required="true" onchange="aae041Change()"/>
		   			<odin:dateEdit property="aae042" label="终止年月" format="Ym" onchange="aae042Change()"/>
		   			<odin:textEdit property="eae030" label="调整值" onchange="eae030Change()" required="true"  value="0"/> 
		   		</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>

<tr valign="top" id="hide2" style="display: none;">
	   <td>
			<odin:groupBox title="导入<社保编码><姓名><身份证><调整金额>">
			<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
			   </tr>			    		   
			</table>
			</odin:groupBox>
	   </td>
</tr> 

</table>


<odin:tab id="tab" width="100%"  height='370' width="780" >
	<odin:tabModel>
	       <odin:tabItem title="调整人员查询结果" id="tab1"></odin:tabItem>
	       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel> 

 	    <odin:tabCont itemIndex="tab1" className="">			
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>	
 			<odin:buttonForToolBar text="取消过滤" handler="doUnFilter" />
 			<odin:separator />
 			<odin:buttonForToolBar text="过滤" handler="doFilter" isLast="true"/>
	 	</odin:toolBar>	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:editgrid property="list" topBarId="myToolBar"   title="调整人员查询结果" filterFunc="doFilterCheck" autoFill="false" width="773" height="280" beforeedit="doReady" sm="row">
			<odin:gridDataModel>
		 		<odin:gridDataCol name="check" />	
		 		<odin:gridDataCol name="aac001" />
		 		<odin:gridDataCol name="aaz001" />
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aae200" />
			  	<odin:gridDataCol name="aae019" />
			  	<odin:gridDataCol name="eae007" />
				<odin:gridDataCol name="eae034" type="float" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn/>
		 		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
		 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
		 		<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="40" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" edited="false" width="35"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="80"/>
				<odin:gridColumn  header="年限" dataIndex="aae200" width="60"/>
				<odin:gridColumn  header="原金额" dataIndex="aae019" width="60"/>
				<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="调整金额" dataIndex="eae034" width="80" editor="number" decimalPrecision="2" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
		       		data:[]
		   		}
			</odin:gridJsonData>		
		</odin:editgrid>
		
	</odin:tabCont>		
	   <odin:tabCont itemIndex="tab2" className="">
			<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
			<odin:editgrid property="list1" topBarId="myToolBar1"  title="错误列表"  width="772"  height="280" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />   
					<odin:gridDataCol name="eae034" /> 
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="120"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="180"/>
			  		<odin:gridColumn  header="调整金额" dataIndex="eae034" width="170"/>
			  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="170" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
		</odin:editgrid>
   </odin:tabCont>	
</odin:tab>	

	<iframe id="downloadURL" height="0" width="0" src=""></iframe>	
	<odin:hidden property="saveData"/>					
	<odin:hidden property="itemsData"/>
</odin:form>
<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			odin.setSelectValue("eae003","11");
		}
		if (MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.setSelectValue("eae003","10");
		}
	});
</script>
</odin:base>
</body>
</html>

