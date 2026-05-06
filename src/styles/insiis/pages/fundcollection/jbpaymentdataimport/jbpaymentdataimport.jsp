<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保缴费信息导入</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/jbpaymentdataimport/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="jbpaymentdataimport.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:ShortcutKey />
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

<odin:groupBox title="导盘" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   	<odin:hidden property="aae013"/>
				   </tr>			    		   
				</table>
</odin:groupBox>

<odin:tab id="tab" width="100%"   height='500'  width="780" tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="银行账号列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel> 
    
<odin:tabCont itemIndex="tab1" className="">		

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac068" codeType="EAC068" ></odin:gridSelectColJs>
<odin:editgrid property="list"   width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aae135" />
	 
	  <odin:gridDataCol name="eab009" />
	  <odin:gridDataCol name="eab030" />
	  	  <odin:gridDataCol name="aae003" />
		<odin:gridDataCol name="aac013" />
		<odin:gridDataCol name="aaz289" />
		<odin:gridDataCol name="aaz157" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="aaz159" />
		<odin:gridDataCol name="aaz001" />
		<odin:gridDataCol name="aic020" />
		<odin:gridDataCol name="jfxz" />
		<odin:gridDataCol name="aae058" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="jfbt" />
	  <odin:gridDataCol name="aae079" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="ac01"  width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="名字" width="70" dataIndex="aac003" editor="text"  edited="false"/>
	  <odin:gridColumn   header="身份证" width="140" dataIndex="aae135" editor="text" edited="false"/>
	   <odin:gridColumn   header="户口性质" dataIndex="aac013"  width="80" editor="text" codeType="AAC013"  editor="select" edited="true"/>
	    
	    <odin:gridColumn   header="缴费档次" width="140" dataIndex="aaz289" editor="text"codeType="AAZ289" editor="select"   edited="true" /> 
	    <odin:gridColumn   header="单位编码" width="70" dataIndex="aab001" editor="text" edited="true"/>
 	
      <odin:gridColumn   header="镇/街道" width="90" dataIndex="eab009"   codeType="EAB009"  editor="select" edited="true"/>
	  <odin:gridColumn   header="社区/村" width="80" dataIndex="eab030"  codeType="EAB030"  editor="select"    edited="true" /> 
 	 <odin:gridColumn   header="缴费金额" width="80" dataIndex="aae058"  editor="text" edited="true" />
	  <odin:gridColumn   header="所属年度" width="80" dataIndex="aae003"  editor="text" edited="true" />
 	  <odin:gridColumn   header="缴费时间" width="120" dataIndex="aae079" editor="text" edited="true"   />
 	  <odin:gridColumn   header="缴费性质" width="120" dataIndex="jfxz"  edited="true"   />
 	   <odin:gridColumn   header="人员保险明细ID" width="120" dataIndex="aaz157"  hidden="true" edited="true"   />
 	     <odin:gridColumn   header="人员ID" width="120" dataIndex="aac001"  hidden="true" edited="true"   />
 	    <odin:gridColumn   header="人员参保关系ID" width="120" dataIndex="aaz159"   hidden="true" edited="true"   />
 	   <odin:gridColumn   header="缴费补贴" width="200" dataIndex="jfbt" editor="text" edited="true"   isLast="true"/>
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
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac068" codeType="EAC068" ></odin:gridSelectColJs>
<odin:editgrid property="list1" topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
     
	  <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aae135" />
	 
	  <odin:gridDataCol name="eab009" />
	  <odin:gridDataCol name="eab030" />
	  	  <odin:gridDataCol name="aae003" />
		<odin:gridDataCol name="aac013" />
		<odin:gridDataCol name="aaz289" />
		<odin:gridDataCol name="aaz001" />
		<odin:gridDataCol name="aic020" />
		<odin:gridDataCol name="jfxz" />
		<odin:gridDataCol name="aae058" />
		<odin:gridDataCol name="errorMessage" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="jfbt" />
	  <odin:gridDataCol name="aae079" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridColumn   header="缴费性质" width="120" dataIndex="jfxz"  edited="true"   />
  	    <odin:gridColumn   header="错误信息" width="120" dataIndex="errorMessage"  edited="true"  />
	  <odin:gridColumn   id="yes" header="名字" width="70" dataIndex="aac003"   edited="false"/>
	  <odin:gridColumn   header="身份证" width="140" dataIndex="aae135"  edited="false"/>
	   <odin:gridColumn   header="户籍性质" dataIndex="aac013"  width="80"  codeType="AAC013"  editor="select" edited="false"/>
	    
	    <odin:gridColumn   header="缴费档次" width="140" dataIndex="aaz289" codeType="AAZ289" editor="select"   edited="false" /> 
	    <odin:gridColumn   header="单位编码" width="70" dataIndex="aab001"  edited="false"/>
 	
      <odin:gridColumn   header="镇/街道" width="90" dataIndex="eab009"   codeType="EAB009"  editor="select" edited="false"/>
	  <odin:gridColumn   header="社区/村" width="80" dataIndex="eab030"  codeType="EAB030"  editor="select"    edited="false" /> 
 	 <odin:gridColumn   header="缴费金额" width="80" dataIndex="aae058"   edited="true" />
	  <odin:gridColumn   header="所属年度" width="80" dataIndex="aae003"   edited="true" />
 	  <odin:gridColumn   header="缴费时间" width="120" dataIndex="aae079"  edited="true"   />
 	 
 	   <odin:gridColumn   header="缴费补贴" width="200" dataIndex="jfbt"  edited="true"   isLast="true" />
 	  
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


