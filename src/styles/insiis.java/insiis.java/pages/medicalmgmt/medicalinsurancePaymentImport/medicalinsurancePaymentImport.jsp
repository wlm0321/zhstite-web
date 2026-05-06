<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>扣款数据导入</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>  
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicalinsurancePaymentImport/SaveAction.do?method=save"  method="post">


<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="medicalinsurancePaymentImport.js"></script>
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
       <odin:tabItem title="导入扣款数据列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="导入扣款数据错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
 
<odin:tabCont itemIndex="tab1" >		

<odin:gridSelectColJs name="aae140" codeType="eae020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020" ></odin:gridSelectColJs>

<odin:editgrid  property="list"  topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="导入扣款数据列表" >
<odin:gridJsonDataModel>
	 	       <odin:gridDataCol name="check"/>
	 	       <odin:gridDataCol name="abc100"/>
	 	       <odin:gridDataCol name="aaz273"/>
	 	       <odin:gridDataCol name="aaz107"/>
	 	       <odin:gridDataCol name="aae044"/>
	 	       <odin:gridDataCol name="aae140"/>
	 	       <odin:gridDataCol name="eae020"/>
	 	       <odin:gridDataCol name="aaa027"/>
		 	   <odin:gridDataCol name="aae002"/>
		 	   <odin:gridDataCol name="aae030"/>
		 	   <odin:gridDataCol name="aae031"/>
		 	   <odin:gridDataCol name="ekb020"/>
		 	   <odin:gridDataCol name="akb071"/>
		 	   <odin:gridDataCol name="akb070"/>
		 	   <odin:gridDataCol name="ekb027"/>
		 	   <odin:gridDataCol name="aka016"/>
		 	   <odin:gridDataCol name="aae100"/>
		 	   <odin:gridDataCol name="aae011"/>
		 	   <odin:gridDataCol name="aae036"/>
		 	   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
				<odin:gridColumn header="selectall" width="30" dataIndex="check"  edited="false" checkBoxClick="checkJBclick" editor="checkbox" />
				  <odin:gridColumn   header="序号" width="60" dataIndex="abc100" editor="text" edited="false" hidden="true"/>
			 	  <odin:gridColumn   header="医疗机构费用结算审核扣款数据ID" width="100" dataIndex="aaz273" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="定点医疗机构编码" width="120" dataIndex="aaz107" editor="text" edited="false" />
			  	  <odin:gridColumn   header="医疗服务机构名称" width="130" dataIndex="aae044" editor="text" edited="false" />
			  	  <odin:gridColumn   header="险种类型" width="100" dataIndex="aae140" codeType="eae020" editor="select" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="医保小险种类型" width="100" dataIndex="eae020" codeType="eae020" editor="select" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="统筹区编码" width="100" dataIndex="aaa027" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="业务年月" width="100" dataIndex="aae002" editor="text" edited="false" />
			  	  <odin:gridColumn   header="开始日期" width="100" dataIndex="aae030" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="结束日期" width="100" dataIndex="aae031" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="审核扣款金额" width="100" dataIndex="ekb020" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="阳光医保审核扣款金额" width="150" dataIndex="akb071" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="诚信金扣款金额" width="100" dataIndex="akb070" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="调整金额" width="100" dataIndex="ekb027" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="结算标志" width="100" dataIndex="aka016" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="有效标志" width="100" dataIndex="aae100" editor="text" edited="false" hidden="true"/>
		          <odin:gridColumn   header="经办人" width="100" dataIndex="aae011" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="经办时间" width="100" dataIndex="aae036" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="备注" width="100" dataIndex="aae013" editor="text" edited="false" isLast="true" />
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
	 	       <odin:gridDataCol name="aaz273"/>
	 	       <odin:gridDataCol name="aaz107"/>
	 	       <odin:gridDataCol name="akb020"/>
	 	       <odin:gridDataCol name="aae044"/>
	 	       <odin:gridDataCol name="aae140"/>
	 	       <odin:gridDataCol name="eae020"/>
	 	       <odin:gridDataCol name="aaa027"/>
		 	   <odin:gridDataCol name="aae002"/>
		 	   <odin:gridDataCol name="aae030"/>
		 	   <odin:gridDataCol name="aae031"/>
		 	   <odin:gridDataCol name="ekb020"/>
		 	   <odin:gridDataCol name="akb071"/>
		 	   <odin:gridDataCol name="akb070"/>
		 	   <odin:gridDataCol name="ekb027"/>
		 	   <odin:gridDataCol name="aka016"/>
		 	   <odin:gridDataCol name="aae100"/>
		 	   <odin:gridDataCol name="aae011"/>
		 	   <odin:gridDataCol name="aae036"/>
		 	   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	 			  <odin:gridColumn   header="错误信息" width="140" dataIndex="error" editor="text"  /> 
	              <odin:gridColumn   header="序号" width="60" dataIndex="abc100" editor="text" edited="false" hidden="true"/>
			 	  <odin:gridColumn   header="医疗机构费用结算审核扣款数据ID" width="100" dataIndex="aaz273" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="医疗服务机构编号" width="100" dataIndex="aaz107" editor="text" edited="false" />
			  	  <odin:gridColumn   header="医疗服务机构名称" width="120" dataIndex="aae044" editor="text" edited="false" />
			  	  <odin:gridColumn   header="险种类型" width="100" dataIndex="aae140" codeType="eae020" editor="select" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="医保小险种类型" width="100" dataIndex="eae020" codeType="eae020" editor="select" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="统筹区编码" width="100" dataIndex="aaa027" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="业务年月" width="100" dataIndex="aae002" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="开始日期" width="100" dataIndex="aae030" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="结束日期" width="100" dataIndex="aae031" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="审核扣款金额" width="100" dataIndex="ekb020" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="阳光医保审核扣款金额" width="150" dataIndex="akb071" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="诚信金扣款金额" width="100" dataIndex="akb070" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="调整金额" width="100" dataIndex="ekb027" editor="text" edited="false"/>
			  	  <odin:gridColumn   header="结算标志" width="100" dataIndex="aka016" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="有效标志" width="100" dataIndex="aae100" editor="text" edited="false" hidden="true"/>
		          <odin:gridColumn   header="经办人" width="100" dataIndex="aae011" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="经办时间" width="100" dataIndex="aae036" editor="text" edited="false" hidden="true"/>
			  	  <odin:gridColumn   header="备注" width="100" dataIndex="aae013" editor="text" edited="false" isLast="true" />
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


