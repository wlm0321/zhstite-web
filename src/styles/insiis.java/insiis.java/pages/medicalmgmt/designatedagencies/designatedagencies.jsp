<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构类号数据导入</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>  
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/designatedgencies/SaveAction.do?method=save"  method="post">


<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="designatedagencies.js"></script>
<script type="text/javascript" src="checkmedcainfoStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/> 
	<odin:opLogButtonForToolBar/> 
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />
	<odin:buttonForToolBar text="下载模板"  handler="otpExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>    
			<td height="26" >&nbsp;</td> 
		</tr>
</table>
			<odin:hidden property="saveData"/>	      

<odin:groupBox title="导盘" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
</odin:groupBox>

<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="导入数据列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="导入数据错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
 
<odin:tabCont itemIndex="tab1" >		

<odin:gridSelectColJs name="aae140" codeType="eae020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>

<odin:editgrid  property="list"  topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="导入数据列表" >
<odin:gridJsonDataModel>
	 	       <odin:gridDataCol name="check"/>
	 	       <odin:gridDataCol name="abc100"/>
	 	       <odin:gridDataCol name="aaz107"/>
	 	       <odin:gridDataCol name="aae044"/>
	 	       <odin:gridDataCol name="akb029"/>
	 	       <odin:gridDataCol name="akb030"/>
	 	       <odin:gridDataCol name="ekf004"/>
	 	       <odin:gridDataCol name="akb031"isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
				<odin:gridColumn header="selectall" width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" />
				  <odin:gridColumn   header="序号" width="60" dataIndex="abc100" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="定点医疗机构编码" width="120" dataIndex="aaz107" editor="text" edited="false" />
			  	  <odin:gridColumn   header="医疗服务机构名称" width="130" dataIndex="aae044" editor="text" edited="false" />
			  	  <odin:gridColumn   header="排列序号" width="100" dataIndex="akb029"editor="text" edited="false"/>
			  	  <odin:gridColumn   header="类号" width="100" dataIndex="akb030" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="管理员" width="100" dataIndex="ekf004" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="尾号" width="100" dataIndex="akb031"editor="text" edited="false" isLast="true" />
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
<odin:gridSelectColJs name="aae140" codeType="eae020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>
<odin:editgrid property="list1" topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
      		   <odin:gridDataCol name="error" />
	 	       <odin:gridDataCol name="check"/>
	 	        <odin:gridDataCol name="abc100"/>
	 	       <odin:gridDataCol name="aaz107"/>
	 	       <odin:gridDataCol name="aae044"/>
	 	       <odin:gridDataCol name="akb029"/>
	 	       <odin:gridDataCol name="akb030"/>
	 	       <odin:gridDataCol name="ekf004"/>
	 	       <odin:gridDataCol name="akb031"isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	 			  <odin:gridColumn   header="错误信息" width="180" dataIndex="error" editor="text"  /> 
			 	  <odin:gridColumn   header="序号" width="60" dataIndex="abc100" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="定点医疗机构编码" width="120" dataIndex="aaz107" editor="text" edited="false" />
			  	  <odin:gridColumn   header="医疗服务机构名称" width="130" dataIndex="aae044" editor="text" edited="false" />
			  	  <odin:gridColumn   header="排列序号" width="100" dataIndex="akb029"editor="text" edited="false"/>
			  	  <odin:gridColumn   header="类号" width="100" dataIndex="akb030" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="管理员" width="100" dataIndex="ekf004" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="尾号" width="100" dataIndex="akb031"editor="text" edited="false" isLast="true" />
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
<tags:SysParam/>


