<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品批量导入</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medcaimport/SaveAction.do?method=save" method="post">


<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="medcaimport.js"></script>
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
       <odin:tabItem title="导入药品列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="导入错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel> 
    
<odin:tabCont itemIndex="tab1" className="">		
<odin:gridSelectColJs name="aka063" codeType="AKA063" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_1" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_2" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_3" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_4" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_5" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_6" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka039" codeType="AKA039" ></odin:gridSelectColJs>
<odin:editgrid property="list"   width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
     		<odin:gridDataCol name="check"/>
	 	       <odin:gridDataCol name="check"/>
	 	       <odin:gridDataCol name="ake001"/>
	 	       <odin:gridDataCol name="ake002"/>
	 	       <odin:gridDataCol name="aka062"/>
	 	       <odin:gridDataCol name="aka070"/>
	 	       <odin:gridDataCol name="aae013"/>
		 	   <odin:gridDataCol name="aka044"/>
		 	   <odin:gridDataCol name="aka043"/>
		 	   <odin:gridDataCol name="aka061"/>
		 	   <odin:gridDataCol name="aka040"/>
		 	   <odin:gridDataCol name="aka074"/>
		 	   <odin:gridDataCol name="aka052"/>
		 	   <odin:gridDataCol name="aka041"/>
		 	   <odin:gridDataCol name="aka042"/>
		 	   <odin:gridDataCol name="eke001"/>
		 	   <odin:gridDataCol name="eke047"/>
		 	   <odin:gridDataCol name="eke004"/>
		 	   <odin:gridDataCol name="aae030"/>
		 	   <odin:gridDataCol name="aae031"/>
		 	   <odin:gridDataCol name="aka063"/>
		 	   <odin:gridDataCol name="aka039"/>
		 	    <odin:gridDataCol name="aka065_1"/>
		 	   		 	   <odin:gridDataCol name="aka065_2"/>
		 	   		 	   <odin:gridDataCol name="aka065_3"/>
		 	   		 	   <odin:gridDataCol name="aka065_4"/>
		 	   		 	   <odin:gridDataCol name="aka065_5"/>
		 	   		 	   <odin:gridDataCol name="aka065_6" isLast="ture"/>
		 	   
</odin:gridJsonDataModel>
<odin:gridColumnModel>
				<odin:gridColumn header="selectall" gridName="ac01"  width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" edited="true"/>
			 	  <odin:gridColumn   header="医保编码" width="100" dataIndex="ake001" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="医保中文名字" width="100" dataIndex="ake002" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="英文名字" width="100" dataIndex="aka062" editor="text" edited="false"/>
			   	  <odin:gridColumn   header="医保文件类型" width="100" dataIndex="aka070" editor="text" edited="false"/>
			   	  <odin:gridColumn   header="备注" width="100" dataIndex="aae013" editor="text" edited="false"/>
			      <odin:gridColumn   header="招标产品编码" width="100" dataIndex="aka044" editor="text" edited="false"/>
			      <odin:gridColumn   header="招标药品通用名" width="100" dataIndex="aka043" editor="text" edited="false"/>
			      <odin:gridColumn   header="商品名" width="100" dataIndex="aka061" editor="text" edited="false"/>
			      <odin:gridColumn   header="剂型" width="100" dataIndex="aka040" editor="text" edited="false"/>
			      <odin:gridColumn   header="规格" width="100" dataIndex="aka074" editor="text" edited="false"/>
			      <odin:gridColumn   header="单位" width="100" dataIndex="aka052" editor="text" edited="false"/>
			      <odin:gridColumn   header="转换比" width="100" dataIndex="aka041" editor="text" edited="false"/>
			      <odin:gridColumn   header="包装材质" width="100" dataIndex="aka042" editor="text" edited="false"/>
			      <odin:gridColumn   header="生产企业" width="100" dataIndex="eke001" editor="text" edited="false"/>
			      <odin:gridColumn   header="限制标记" width="100" dataIndex="eke047" editor="text" edited="false"/>
			      <odin:gridColumn   header="目录批次" width="100" dataIndex="eke004" editor="text" edited="false"/>
			      <odin:gridColumn   header="生效时间" width="100" dataIndex="aae030" editor="text" edited="false"/>
			      <odin:gridColumn   header="结束时间" width="100" dataIndex="aae031" editor="text" edited="false"/>
				  <odin:gridColumn   header="收费类别" width="140" dataIndex="aka063" editor="text"codeType="AKA063" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="目录范围" width="140" dataIndex="aka039" editor="text"codeType="AKA039" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="基本医疗" width="140" dataIndex="aka065_1" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="离休" width="140" dataIndex="aka065_2" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="老办法" width="140" dataIndex="aka065_3" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="工伤" width="140" dataIndex="aka065_4" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="生育" width="140" dataIndex="aka065_5" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
				  <odin:gridColumn   header="居民医保" width="140" dataIndex="aka065_6" editor="text"codeType="AKA065" editor="select"   edited="false" isLast="ture"/> 
				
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
<odin:gridSelectColJs name="aka063" codeType="AKA063" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_1" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_2" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_3" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_4" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_5" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065_6" codeType="AKA065" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka039" codeType="AKA039" ></odin:gridSelectColJs>
<odin:editgrid property="list1" topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
      		   <odin:gridDataCol name="errorMessage" />
	 	       <odin:gridDataCol name="ake001"/>
	 	       <odin:gridDataCol name="ake002"/>
	 	       <odin:gridDataCol name="aka062"/>
	 	       <odin:gridDataCol name="aka070"/>
	 	       <odin:gridDataCol name="aae013"/>
		 	   <odin:gridDataCol name="aka044"/>
		 	   <odin:gridDataCol name="aka043"/>
		 	   <odin:gridDataCol name="aka061"/>
		 	   <odin:gridDataCol name="aka040"/>
		 	   <odin:gridDataCol name="aka074"/>
		 	   <odin:gridDataCol name="aka052"/>
		 	   <odin:gridDataCol name="aka041"/>
		 	   <odin:gridDataCol name="aka042"/>
		 	   <odin:gridDataCol name="eke001"/>
		 	   <odin:gridDataCol name="eke047"/>
		 	   <odin:gridDataCol name="eke004"/>
		 	   <odin:gridDataCol name="aae030"/>
		 	   <odin:gridDataCol name="aae031"/>
		 	   <odin:gridDataCol name="aka063"/>
		 	   <odin:gridDataCol name="aka039"/>
		 	   		 	   <odin:gridDataCol name="aka065_1"/>
		 	   		 	   <odin:gridDataCol name="aka065_2"/>
		 	   		 	   <odin:gridDataCol name="aka065_3"/>
		 	   		 	   <odin:gridDataCol name="aka065_4"/>
		 	   		 	   <odin:gridDataCol name="aka065_5"/>
		 	   		 	   <odin:gridDataCol name="aka065_6" isLast="true"/>
		 	  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn   header="错误信息" width="140" dataIndex="errorMessage" editor="text"  /> 
 	  <odin:gridColumn   header="医保编码" width="100" dataIndex="ake001" editor="text"  />
  	  <odin:gridColumn   header="医保中文名字" width="100" dataIndex="ake002" editor="text" edited="false"/>
  	  <odin:gridColumn   header="英文名字" width="100" dataIndex="aka062" editor="text" edited="false"/>
   	  <odin:gridColumn   header="医保文件类型" width="100" dataIndex="aka070" editor="text" edited="false"/>
   	  <odin:gridColumn   header="备注" width="100" dataIndex="aae013" editor="text" edited="false"/>
      <odin:gridColumn   header="招标产品编码" width="100" dataIndex="aka044" editor="text" edited="false"/>
      <odin:gridColumn   header="招标药品通用名" width="100" dataIndex="aka043" editor="text" edited="false"/>
      <odin:gridColumn   header="商品名" width="100" dataIndex="aka061" editor="text" edited="false"/>
      <odin:gridColumn   header="剂型" width="100" dataIndex="aka040" editor="text" edited="false"/>
      <odin:gridColumn   header="规格" width="100" dataIndex="aka074" editor="text" edited="false"/>
      <odin:gridColumn   header="单位" width="100" dataIndex="aka052" editor="text" edited="false"/>
      <odin:gridColumn   header="转换比" width="100" dataIndex="aka041" editor="text" edited="false"/>
      <odin:gridColumn   header="包装材质" width="100" dataIndex="aka042" editor="text" edited="false"/>
      <odin:gridColumn   header="生产企业" width="100" dataIndex="eke001" editor="text" edited="false"/>
      <odin:gridColumn   header="限制标记" width="100" dataIndex="eke047" editor="text" edited="false"/>
      <odin:gridColumn   header="目录批次" width="100" dataIndex="eke004" editor="text" edited="false"/>
      <odin:gridColumn   header="生效时间" width="100" dataIndex="aae030" editor="text" edited="false"/>
      <odin:gridColumn   header="结束时间" width="100" dataIndex="aae031" editor="text" edited="false"/>
	  <odin:gridColumn   header="收费类别" width="140" dataIndex="aka063" editor="text"codeType="AKA063" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="目录范围" width="140" dataIndex="aka039" editor="text"codeType="AKA039" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="基本医疗" width="140" dataIndex="aka065_1" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="离休" width="140" dataIndex="aka065_2" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="老办法" width="140" dataIndex="aka065_3" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="工伤" width="140" dataIndex="aka065_4" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="生育" width="140" dataIndex="aka065_5" editor="text"codeType="AKA065" editor="select"   edited="false" /> 
	  <odin:gridColumn   header="居民医疗" width="140" dataIndex="aka065_6" editor="text"codeType="AKA065" editor="select"   edited="false"  isLast="true"/> 
		  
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


