<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老人员街道导入</title>
<odin:head/>

<script type="text/javascript" src="StreetImport.js"></script>
<script type="text/javascript" src="checkInfoIsRightStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/streetimport/SaveAction.do?method=save" method="post">	
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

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
						<odin:groupBox title="街道信息">
						<table width="100%"  cellpadding="0" cellspacing="0" >
						<odin:tabLayOut/>  
						   <tr>
						  		
				           		 <odin:select property="eab009" label="所属镇/街道" codeType="eab009" size="24" required="true" />
					   			 <odin:select property="eab030" label="所属社区"   codeType="eab030" size="24" />
					   			<td></td><td></td>
						   </tr>
						   <tr>				      	
								<odin:textEdit property="aae013" label="备注" size="100"  colspan="6"/>
							</tr>			    		   			    		   
						</table>
						</odin:groupBox>
				   </td>	
				</tr>    
				<tr valign="top">
				   <td>
						<odin:groupBox title="街道导入(盘片格式<社保编码><姓名> <身份证> )">
						<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
						   </tr>			    		   
						</table>
						</odin:groupBox>
				   </td>
				</tr> 	
			<odin:hidden property="saveData"/>	      
</table>




<odin:tab id="tab" width="100%"   height='390'  width="780"   tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="街道人员列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">					   		
			<odin:editgrid property="list" title="街道人员列表" width="780" height="300"  autoFill="false" beforeedit="doReady" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aaz001"/>	
					<odin:gridDataCol name="aac001"/>	
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae159" /> 
					<odin:gridDataCol name="aae135" isLast="true"/> 					
					
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
					<odin:gridColumn  header="单位编码"  dataIndex="aaz001" width="100" hidden="true"/>
					<odin:gridColumn  header="人员内码"  dataIndex="aac001" width="100" hidden="true"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="100"/>
			  		<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" width="100" hidden="true"/>  		
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"isLast="true"/>
			  		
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
			
			<odin:gridSelectColJs name="eab009" codeType="eab009" ></odin:gridSelectColJs>
			<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表"  width="780"  height="300" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />   
					
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="120"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="180"/>
			  		<odin:gridColumn  header="街道" dataIndex="eab009" width="180" edited="false" editor="select" codeType="eab009"/>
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
</odin:form>
<iframe id="downloadURL" height="0" width="0" src=""></iframe>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

