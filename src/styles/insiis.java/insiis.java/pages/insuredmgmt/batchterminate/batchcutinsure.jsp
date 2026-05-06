<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="batchcutinsure.js"></script>
<script type="text/javascript" src="checkUnitsInsureStateStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
    <odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
    <odin:buttonForToolBar  text="盘片导出(<u>E</u>)"  handler="excelOrgEmployee" />	
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/batchterminate/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			  	   <odin:hidden property="aab001_" />
				   <odin:hidden property="aab004_" />
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td> 
  </tr>
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			    <tr><td colspan="8">
			      <div align="left"><font color="red" style="font-weight:bold">(减少原因与失业保险金相关联,请按实际选择)</font></div>
			      </td>
			   </tr>
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" editor="false"  filter="(aaa102 in('05','30'))"   required="true" 
	     onchange="filterAae160()" />  				<!-- <odin:select property="aae160" label="变动原因" codeType="AAE160"  required="true"/>-->
				 <odin:dateEdit property="aae035_str" label="缴费截止年月"  required="true"  format="Ym" onchange="checkaae035()"/>
			   </tr>	
			   <tr>
			     <odin:select property="aab033" label="征收方式" codeType="AAB033" value="2" required="true"  /> 
			     <td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="impExcelFlag" onclick="changeFlag()" /></td>
			      	<td nowrap="nowrap"><odin:checkbox property="checked" label="是否允许退费"  disabled="true" /></td>
			     <odin:hidden property="checkFlag" value="false"/>
			     <odin:hidden property="check" value="false"/>
			  </tr>	   		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>  
   <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
   </tr>         
  <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证> <变动年月><变动原因>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

<!--  pageSize="20" 
      url="/common/pageQueryAction.do?method=query" width="780" height="400" isFirstLoadData="true" -->

	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:editgrid property="ac01"  topBarId="myToolBar1" title="参保人员列表"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="aae035"/> 
  <odin:gridDataCol name="aae160"/> 
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50" hidden="false"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="100" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" edited="false"/>
  <odin:gridColumn  header="变动年月" dataIndex="aae035" edited="true"  editor="number"  width="100"/>
  <odin:gridColumn  header="变动原因" dataIndex="aae160" width="150" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>



<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="aae035" />
</odin:form>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" applyTo="div_ab02" width="780" height="150" autoFill="false" >
<odin:gridJsonDataModel>
     
	  <odin:gridDataCol name="aae140"/>
	   <odin:gridDataCol name="ezd001"/>
	  <odin:gridDataCol name="aaz289"  /> 
	  <odin:gridDataCol name="aab033"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn  id="yes" header="险种类型" width="100" dataIndex="aae140" editor="select"  edited="false"/>
	    <odin:gridColumn   header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  editorId="aaz289_filter" edited="false"  editor="select" width="260"/>
	  <odin:gridColumn  header="征收方式" dataIndex="aab033" codeType="AAB033" edited="false" editor="select" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<script>
	Ext.onReady(function(){	
	 odin.setSelectValue("aac050","05");
	 var aae160;
	  odin.loadDataForSelectStore('aae160','AAE160',"JY",null);
	   //odin.setSelectValue("aae160","01");
		time();
					 document.all.checked.checked=false;
	   	 document.all.checked.value="0";
		//document.all.aae035_str.value=format("YM")
		var aab001='<%=request.getParameter("aab001")%>';
		if(aab001!="null"&&aab001!=""){
		    document.all.aab001.value=aab001;
		    document.all.impExcelFlag.checked=true;
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetCorpInfoByCodeAction.do?method=getCorpInfoByCode",
							{'aab001':aab001},getCorpInfoSuccess,getCorpInfoFailure);
		}
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

