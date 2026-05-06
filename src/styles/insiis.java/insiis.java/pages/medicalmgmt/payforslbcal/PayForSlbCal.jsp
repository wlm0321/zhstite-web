<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休包干费节余发放统计</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PayForSlbCal.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script>
      function doSave()
	  {
	      alert('按钮单击事件触发！');     
	  }
</script>   

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="onSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforslbcal/SaveAction.do?method=save" method="post">

<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		        
    <odin:textEdit property="aae001" label="年度"  maxlength="4" required="true" />
     <odin:select  property="eke103" label="发放方式"  value='1'  codeType="EKE103"  filter=" aaa102!='0'"  />
  
	 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	 <odin:hidden property="aaz107" />
	 <odin:hidden property="akb020" />
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
 
<odin:hidden property="flag" />
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eka024" codeType="eka024"/>
<odin:editgrid property="grid1" autoFill="false" title="离休人员包干费信息" width="778" height="380">
<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aab004"/>
     <odin:gridDataCol name="aae044"/>
    <odin:gridDataCol name="aab0041"/>
   <odin:gridDataCol name="elc007" isLast="true" />
  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
   <odin:gridColumn  header="人员编码" dataIndex="eac001"  edited="true" editor="text"   width="70"/>  
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
  <odin:gridColumn  header="aac001" dataIndex="aac001"   hidden="true"  width="70"/>  
   <odin:gridColumn  header="单位名称" dataIndex="aab004"     width="230"/>
    <odin:gridColumn  header="单位名称" dataIndex="aae044"     width="230"/>
   <odin:gridColumn  header="原单位名称"  dataIndex="aab0041"  width="270"  />
  <odin:gridColumn  header="领取包干费" dataIndex="elc007"  edited="true" isLast="true" width="70"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>    
        {
	        data:[]       
	    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script type="text/javascript">

Ext.onReady(function(){
	    var date =SysParam.sysdate	;
	      
	    document.all.aae001.value=date.format('Y');
	    
	   
	});

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

