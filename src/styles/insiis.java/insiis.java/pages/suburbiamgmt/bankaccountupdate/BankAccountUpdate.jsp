<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银行帐号更新导入</title>
<odin:head/>

<script type="text/javascript" src="BankAccountUpdate.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/bankaccountupdate/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center" >  
				<tr>
					<td>
						<odin:groupBox title="银行信息">
						<table width="100%"  cellpadding="0" cellspacing="0" >
						<odin:tabLayOut/>  
						   <tr>
				           		<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" required="true" />
					   			<odin:select property="eac158" label="盘片格式" codeType="eac158" size="24" required="true"   onchange="checkperson"/>
					   			<td></td><td></td>
						   </tr>			    		   			    		   
						</table>
						</odin:groupBox>
				   </td>	
				</tr>    
				<tr valign="top">
				   <td>
						<odin:groupBox title="帐号导入(盘片格式<社保编码><姓名> <身份证><银行账号> )">
						<table border="0"      align="center" width="100%"  cellpadding="0" cellspacing="0"  id="aaaaa" style="display: none;">
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
						   </tr>			    		   
						</table>
						</odin:groupBox>
				   </td>
				</tr> 	
			<odin:hidden property="saveData"/>	      
</table>



<odin:gridSelectColJs name="enc010" codeType="ENC010" ></odin:gridSelectColJs> 
<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="银行账号列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">	
   			<odin:toolBar property="myToolBar3">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData3" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>					   		
			<odin:editgrid property="list" topBarId="myToolBar3" title="银行帐号列表" width="770" height="440" autoFill="false" beforeedit="doReady" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aac001"/>	
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" /> 
					<odin:gridDataCol name="aic162" />  
					<odin:gridDataCol name="enc010" />  
					<odin:gridDataCol name="aae010" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
					<odin:gridColumn  header="人员内码"  dataIndex="aac001" width="120" hidden="true"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="120"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="120"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
			  		<odin:gridColumn  header="退休时间" dataIndex="aic162" width="120" hidden="true"/>
			  		<odin:gridColumn  header="人员类型" dataIndex="enc010" width="120"  codeType="ENC010" editor="select" edited="false"/>
			  		<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="300" isLast="true" />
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
			<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表"  width="770"  height="420" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />   
					<odin:gridDataCol name="aae010" /> 
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="100"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="160"/>
			  		<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="200"/>
			  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="200" isLast="true" />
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

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

