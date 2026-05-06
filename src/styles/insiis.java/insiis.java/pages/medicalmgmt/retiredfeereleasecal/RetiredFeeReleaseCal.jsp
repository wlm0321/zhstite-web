<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休人员包干费发放统计</title>
<odin:head/>
</head>
<tags:SysParam/>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RetiredFeeReleaseCal.js"></script>
<script type="text/javascript" src="queryByRetireStub.js"></script>
<br>
<br>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>C</U>)" handler="onSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form action="/com/insigma/siis/local/module/common/feereleasecal/SaveRetireAction.do?method=saveRetire">
<table width="98%" >
<tr>
 <td>
  <odin:groupBox title="查询信息">
   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
    <tr>		        
     <odin:textEdit property="eke054" label="年度" required="true" />
  <odin:select  property="eke084" label="发放方式"  value='2'  codeType="eke084"  filter=" aaa102   in ('2','4')"  />
   </tr>
	<tr>
		 <tags:BasicPeopleInfoSimple  inputWidth="130"   />					   		
		 <td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	</tr>
    
   </table>
  </odin:groupBox> 
 </td>
</tr>
</table>
<odin:hidden property="flag" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>
<odin:gridSelectColJs name="eaz002" codeType="eaz002"/>
<odin:editgrid property="grid1" autoFill="false" title="离休人员包干费信息" width="778" height="300" beforeedit="doChange">
<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aab004"/>
   <odin:gridDataCol name="akc021"/>
   <odin:gridDataCol name="eke083" type="float"/>
   <odin:gridDataCol name="eke084" />
   <odin:gridDataCol name="aaz308" />
       <odin:gridDataCol name="aae044"/>
    <odin:gridDataCol name="aab0041"/>
   
   <odin:gridDataCol name="eaz002" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001"    edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"/>
  <odin:gridColumn  header="单位" dataIndex="aab004"  width="100"/> 
  <odin:gridColumn  header="待遇类别" dataIndex="akc021"  editor="select" edited="false" width="105"/>
  <odin:gridColumn  header="应发包干费" dataIndex="eke083" edited="true" editor="number" width="100"/>
  <odin:gridColumn  header="发放方式" dataIndex="eke084" editor="select" edited="false" width="120"/>
  <odin:gridColumn  header="人员ID" dataIndex="aaz308"  hidden="true" />
  <odin:gridColumn  header="审核状态" dataIndex="eaz002" editor="select" edited="false" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
<table width="98%">
<tr><td>
<odin:groupBox title="应发信息">
  <table >
	<tr>		        
      <odin:textEdit property="count" label="应发总人数" readonly="true"/>
	  <odin:textEdit property="sum" label="应发总金额" readonly="true"/>
  	</tr>
  </table>
</odin:groupBox>
</td></tr>
</table>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	   var date =SysParam.sysdate	;
	      
	    document.all.eke054.value=date.format('Y');
	//	odin.setSelectValue("aae016","0");	
	});
</script>
</html>

