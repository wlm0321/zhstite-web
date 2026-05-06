<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>低保导入</title>
<odin:head/>
<script type="text/javascript" src="checkAccountStub.js"></script>
<script type="text/javascript" src="DbAccounts.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/dbaccounts/SaveAction.do?method=save" method="post">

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
				<tr valign="top">
				   <td>
						<odin:groupBox title="帐号导入(盘片格式<姓名> <身份证><低保证号码><认定年份><认定行政区> )">
						<table border="0"      align="center" width="100%"  cellpadding="0" cellspacing="0"  id="aaaaa" >
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="50" onchange="excuteExcel()"/></td>
						    <td> <odin:select property="eac068"  codeType="eac068" label="居保人员类别" filter="aaa102 in('13','12')" required="true" ></odin:select></td>
						   </tr>
						</table>
						<table>
							<tr align="left">
								<td><odin:textEdit property="aab301s" label="认定行政区"/> </td>
							</tr> 	
						</table>
						</odin:groupBox>
				   </td>
				</tr>
				
			<odin:hidden property="saveData"/>	      
</table>




<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="人员列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">					   		
			<odin:editgrid property="list" title="列表" width="770" height="440" autoFill="false" beforeedit="doReady" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="AAC003"/>
					<odin:gridDataCol name="AAE135" /> 					
					<odin:gridDataCol name="AAE135S" />  
					<odin:gridDataCol name="AAE002S" />  
					<odin:gridDataCol name="AAB301S" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="AAC003" width="120"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="AAE135" width="150"/>
			  		<odin:gridColumn  header="低保证号码" dataIndex="AAE135S" width="120"/>
			  		<odin:gridColumn  header="认定年份" dataIndex="AAE002S" width="120"/>					  		
			  		<odin:gridColumn  header="认定行政区" dataIndex="AAB301S" width="300" isLast="true" />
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

					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="100"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="160"/>
			  		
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

