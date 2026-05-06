<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休人员包干费发放审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<tags:SysParam/>
</head>
<body>
<odin:base> 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	  <odin:buttonForToolBar text="打印(<U>C</U>)" handler="print1"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<br><br>
<script type="text/javascript" src="RetiredFeeReleaseVerify.js"></script>
<script type="text/javascript" src="retiredQueryStub.js"></script>
<br>
<odin:form action="/com/insigma/siis/local/module/common/feereleasecal/RetiredSaveAction.do?method=retiredSave">
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
	        <tr>	
		     <odin:textEdit property="eke054" label="年度" required="true" />
		   <odin:select  property="eke084" label="发放方式"  value='2'  codeType="eke084"  filter=" aaa102   in ('2','4')"  />
		  
		     <odin:select property="eaz002" codeType="eaz002" label="审核状态" required="true" width="145"/> 		
		   </tr>
		   <tr>
		     <tags:BasicPeopleInfoSimple  inputWidth="130"   />					   		
			 <td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			 </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:hidden property="falg" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>
<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="离休人员包干费信息">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="check"/>
    <odin:gridDataCol name="eac001"/>
    <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aab004"/>
    <odin:gridDataCol name="akc021"/>
    <odin:gridDataCol name="eke083"/>
    <odin:gridDataCol name="eke084"/>
    <odin:gridDataCol name="aaz308"/>
    <odin:gridDataCol name="aac001"/>
    <odin:gridDataCol name="aaz002"/>
    <odin:gridDataCol name="aaz159" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
   <odin:gridColumn  header="aaz002" dataIndex="aaz002" hidden="true" width="100"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001"   edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
  <odin:gridColumn  header="单位" dataIndex="aab004"  width="100"/>
    <odin:gridColumn  header="单位名称" dataIndex="aae044"     width="230"/>
   <odin:gridColumn  header="原单位名称"  dataIndex="aab0041"  width="270"  />
 
  <odin:gridColumn  header="档次" dataIndex="akc021" editor = "select" edited="false" width="105"/>
  <odin:gridColumn  header="应发包干费" dataIndex="eke083"  width="100"/>
  <odin:gridColumn  header="发放方式" dataIndex="eke084" editor = "select" edited="false" width="120"/>
  <odin:gridColumn  header="人员事件ID" dataIndex="aaz308"  hidden="true" />
  <odin:gridColumn  header="人员ID" dataIndex="aac001"  hidden="true" />
  <odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159"  hidden="true"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
		</odin:editgrid>

		
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("eaz002","0");	
		   var date =SysParam.sysdate	;
	      
	    document.all.eke054.value=date.format('Y');
	});
</script>
</odin:base>
</body>
</html>

