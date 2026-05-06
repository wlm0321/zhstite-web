<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销业务维护信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CardReadAccept2.js"></script>
<script type="text/javascript" src="queryCardInfoStub.js"></script>

</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="S" alt="true"  fn="saveInfo"  ></odin:keyMapItem>
    <odin:keyMapItem key="D" alt="true"  fn="deleteInfo"  ></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true"  fn="queryInfo"  ></odin:keyMapItem>
	<odin:keyMapItem key="U" alt="true"  fn="updateInfo"  isLast="true" ></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />	
	     <odin:opLogButtonForToolBar  />	
	     <odin:buttonForToolBar text="新增(<U>S</U>)" handler="saveInfo" iconCls="iconToolBarBtnAdd"  />	    
	     <odin:buttonForToolBar text="删除(<U>d</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"  />	
	     <odin:buttonForToolBar text="查询(<U>q</U>)" handler="queryInfo" iconCls="iconToolBarBtnQuery"  />		
	     <odin:buttonForToolBar text="保存(<U>u</U>)" handler="updateInfo" iconCls="iconToolBarBtnSave" isLast="true" />	
</odin:toolBar>

<tags:BasicMedDuKaInfo  onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/UpdatetimeCardInfoAction.do?method=updatetimeCardInfo" method="post">
<div id="basicinfo">
 <table cellspacing="4">

 	<tr id="tr1">
 	
 		<odin:dateEdit property="aae030" label="生效时间" format="Y-m-d"  size="15" onkeydown="doTab1(this)"  onchange="time(this)"  />
 		<odin:dateEdit property="aae031" label="失效时间" format="Y-m-d"  size="15"   /> 
 	</tr> 
 	
 	<tr>
 	    <odin:select property="ake013" codeType="ake013" label="报销原因"  size="15"   />
 	    <odin:select property="sakb020" codeType="akb020"  hideTrigger="true"    minChars="2"  url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="55"  label="就诊医院"    />
        <odin:textEdit property="gaoji1" label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />					     		     		                    			
 	</tr>	
 	
 	<tr>
 		<odin:textarea property="aae013" label="联系信息"  maxlength="100"  rows="4" colspan="9"   />
 	</tr>
 	
 	<tr>
 	 <odin:hidden property="aaz107" />
 	 <odin:hidden property="aae044" /> 	
 	 <odin:hidden property="aac001" /> 	
 	 <odin:hidden property="aac004" />
 	 <odin:hidden property="aae135" />
 	 <odin:hidden property="aac003" /> 	
 	 <odin:hidden property="eac001" /> 	
 	 <odin:hidden property="aka130" /> 	
 	 <odin:hidden property="akc021" /> 	
 	 <odin:hidden property="eae020" /> 	
 	 <odin:hidden property="aae014" />
 	 <odin:hidden property="eke058" />
 	 <odin:hidden property="flag"   />
 	 <odin:hidden property="sign"   />
 	 </tr> 	
</table>
  <table>
 	 <tr>	
 	    <td colspan="3"></td>
 	    <odin:numberEdit property="ake008" label="发票原件" size="15"  />	  
 	    <odin:numberEdit property="ake007" label="清单" size="15"  />
 	    <odin:numberEdit property="ake006" label="出院小结" size="15"  /> 	   
 	</tr> 
</table>
 </div>
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="业务受理信息" collapsible="true"/>
</odin:form>

<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>
<odin:gridWithPagingTool  property="grid1" autoFill="false" title="业务受理信息" rowDbClick="doDbClick" url="/common/pageQueryAction.do?method=query"  pageSize="2" width="768" height="320" >
<odin:gridJsonDataModel >
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="ake013" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="aae014" />
    <odin:gridDataCol name="slzl" />
  <odin:gridDataCol name="ake008" />
  <odin:gridDataCol name="ake007" />
  <odin:gridDataCol name="ake006" />
  <odin:gridDataCol name="aae013"  />
  <odin:gridDataCol name="eke058"  isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="生效时间"  dataIndex="aae030" width="80" />
  <odin:gridColumn  header="失效时间"  dataIndex="aae031" width="80" />
  <odin:gridColumn  header="报销原因" dataIndex="ake013" width="60" editor="select" edited="false" codeType="AKE013" />
  <odin:gridColumn  header="就诊医院" dataIndex="akb020" width="120"/>
  <odin:gridColumn  header="姓名"    dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="身份证"  dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="性别"    dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="34"/>
  <odin:gridColumn   header="经办时间" dataIndex="aae014" width="80"/>
   <odin:gridColumn   header="受理资料" dataIndex="slzl" width="200"/>
  <odin:gridColumn   header="发票张数" dataIndex="ake008" width="20" hidden="true"/>
  <odin:gridColumn   header="清单" dataIndex="ake007" width="20" hidden="true"/>
  <odin:gridColumn   header="出院小结" dataIndex="ake006" width="20" hidden="true"/>
  <odin:gridColumn  header="联系信息" dataIndex="aae013" width="200"   />
  <odin:gridColumn  header="受理编号" dataIndex="eke058"  width="100" hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<script>
	Ext.onReady(function(){	
	 var nowDate=new Date();
	 var abc=nowDate.format("Y-m-d");
	 document.all.aae030.value=abc;	
	 var year=abc.substring(0,4);
	 var m=Number(abc.substr(5,2))+3; 
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");	 
	
	});
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>



