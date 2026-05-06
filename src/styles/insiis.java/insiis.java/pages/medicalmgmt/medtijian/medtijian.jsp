<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>体检费发放统计</title>
<odin:head/>
</head>
<tags:SysParam/>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="medtijian.js"></script>
<script type="text/javascript" src="queryByRetireStub.js"></script>
<br>
<br>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	 <odin:buttonForToolBar  text="打印(<U>Q</U>)"  handler="allprint" iconCls="iconToolBarBtnSave"/>
	<odin:fill/>
	  <odin:buttonForToolBar text="保存(<U>C</U>)" handler="onSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medtijian/SaveRetireAction.do?method=saveRetire">
<table width="98%" >
<tr>
 <td>
  <odin:groupBox title="查询信息">
   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   	   <odin:tabLayOut />
	        <tr>	
		     <odin:textEdit property="eke054" label="年度" required="true" size ="17"/>
  	<odin:dateEdit property="eaz004beg" label="保存时间" size ="19"></odin:dateEdit>
	<odin:dateEdit property="eaz004end" label="至"    onblur="doEaz004end(this)" size ="19"></odin:dateEdit> 
   <odin:select property="审核状态" label="审核状态" property="eaz002" size="17" data="['9','空'],['0','未审核'],['1','审核通过'],['2','审核不通过'],['3','财务回退']"></odin:select>		 </tr>
		 <tr>
		   	<odin:select  property="eke084" label="发放方式" size ="13" value='1'  codeType="eke084"  filter=" aaa102   in ('1')"  /> 		   	 
		    <tags:BasicPeopleInfoSimple inputWidth="140"/>
   			<odin:select property="akc021" label="人员类别"   codeType="akc021"  size ="15"  filter=" aaa102 not like '4%' and  aaa102 not like '1%' and  aaa102<>'31' and  aaa102<>'50' and aaa102<>'60' and  aaa102<>'70'   "  size="21" /> 
 			 <td align="left" colspan="1"><td><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
 		   	<odin:hidden property="aac003" />
   			<odin:hidden property="aae135" />
   </table>
  </odin:groupBox> 
 </td>
</tr>
</table>
<odin:hidden property="flag" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>
<odin:gridSelectColJs name="eaz002" codeType="eaz002"/>
<odin:editgrid property="grid1" autoFill="false" title="体检费信息" width="778" height="300" beforeedit="doChange">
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
     <odin:gridDataCol name="aaz217"/>
   <odin:gridDataCol name="eaz002" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001"    edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"/>
  <odin:gridColumn  header="应发体检费" dataIndex="eke083" edited="true" editor="number" width="100"/>
   <odin:gridColumn  header="审核状态" dataIndex="eaz002" editor="select" edited="false" width="100" />
  <odin:gridColumn  header="人员ID" dataIndex="aaz308"  hidden="true" />
  <odin:gridColumn  header="保存时间" dataIndex="eaz004" width="120" />
   <odin:gridColumn  header="单位" dataIndex="aab004"  width="100"/> 
   <odin:gridColumn  header="发放方式" dataIndex="eke084" editor="select" edited="false" width="120"/>
  <odin:gridColumn  header="待遇类别" dataIndex="akc021"  editor="select" edited="false" width="105" isLast="true"/>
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

