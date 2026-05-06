<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员批量导入</title>
<odin:head/>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript" src="NbDeadpersonimport.js"></script>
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
						<odin:groupBox title="人员比对信息">
						<table width="100%"  cellpadding="0" cellspacing="0" >
						<odin:tabLayOut/>  
						   <tr>
					   			<odin:select property="eac158" label="盘片格式"    value='03'  readonly='true'   codeType="eac158" size="24" required="true"   onchange="checkperson"/>
					   			<td></td><td></td>
						   </tr>			    		   			    		   
						</table>
						</odin:groupBox>
				   </td>	
				</tr>    
				<tr valign="top">
				   <td>
						<odin:groupBox title="帐号导入(盘片格式<姓名><身份证> )">
						<table border="0"      align="center" width="100%"  cellpadding="0" cellspacing="0"   >
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
						   </tr>			    		   
						</table>
						</odin:groupBox>
				   </td>
				</tr> 	
			<odin:hidden property="saveData"/>	      
</table>


<odin:gridSelectColJs name="eaz998" codeType="EAZ998" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aae116" codeType="AAE116" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="enc001" codeType="ENC001" ></odin:gridSelectColJs>
<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="正确列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">	
   			<odin:toolBar property="myToolBar2">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>					   		
			<odin:editgrid property="list" topBarId="myToolBar2" title="人员列表" width="770" height="440" autoFill="false"  sm="row"   groupCol="hz"  counting="true" grouping="true">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="hz" />
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />		
					<odin:gridDataCol name="aae019" />
					<odin:gridDataCol name="aae101" />
					<odin:gridDataCol name="aae100" />
					
					<odin:gridDataCol name="eaz998"  isLast="true"/> 				
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80" hidden="true"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="50"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
			  		<odin:gridColumn  header="金额" dataIndex="aae019" width="80"/>
			  		<odin:gridColumn  header="农保编码" dataIndex="aae101" width="80"/>
			  		<odin:gridColumn  header="银行账号" dataIndex="aae100" width="80"/>
			  		<odin:gridColumn  header="信息" dataIndex="eaz998"  width="400" isLast="true" />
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
					<odin:gridDataCol name="aae019" />
					<odin:gridDataCol name="aae101" />
					<odin:gridDataCol name="aae100" />
				
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
						<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80" hidden="true"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="50"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
			  		<odin:gridColumn  header="金额" dataIndex="aae019" width="80"/>
			  		<odin:gridColumn  header="农保编码" dataIndex="aae101" width="80"/>
			  		<odin:gridColumn  header="银行账号" dataIndex="aae100" width="80"/>		 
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


</odin:base>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

