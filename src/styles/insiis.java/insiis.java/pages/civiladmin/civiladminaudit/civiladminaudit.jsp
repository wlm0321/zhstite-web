<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保待遇申请审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="civiladminaudit.js"></script>
<script type="text/javascript" src="getinfoforauditStub.js"></script>
</head>
<body>
<odin:base> 
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar text="审核(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/civiladmin/civiladminaudit/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="flag"/>
<odin:hidden property="akc021"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>   
			 <odin:hidden property="aac001"/>
		   </tr> 
		    <tr>
		    <odin:dateEdit property="aae030" label="待遇开始时间" format="Ymd"></odin:dateEdit>	
		    <odin:select property="aae100" codeType="AAE100" label="待遇享受标记" filter=" aaa102 in ('0','3')"></odin:select>  		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:editgrid property="grid1" width="768" height="420" autoFill="false" title="待遇审核信息">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="ekz004"/>
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aac003"/>  
		  <odin:gridDataCol name="aae135"/> 
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae100"/> 
		  <odin:gridDataCol name="akc021"/>
		  <odin:gridDataCol name="eae020" />
		  <odin:gridDataCol name="aae036" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		  <odin:gridColumn header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="待遇申请ID" dataIndex="ekz004" hidden="true"/>
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="65"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" edited="false" width="100"/>
		  <odin:gridColumn  header="待遇开始日期"  dataIndex="aae030" width="80" edited="false"/>
		  <odin:gridColumn  header="待遇享受标记"  dataIndex="aae100" editor="select" width="90" edited="false" codeType="AAE100"/>
		  <odin:gridColumn  header="医疗人员类别"  dataIndex="akc021" editor="select" width="90" edited="false" codeType="AKC021"/>
		  <odin:gridColumn  header="待遇类别"  dataIndex="eae020"  editor="select" codeType="EAE020" edited="false" width="90"/>
		  <odin:gridColumn  header="经办时间"  dataIndex="aae036"   edited="false" width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	 		{
	        	data:[]
	    	}				
		</odin:gridJsonData>		
		</odin:editgrid>
		<script>
		   /** Ext.onReady(function(){
			var date=new Date();
			var mm=date.getMonth()+1;
			mm=(mm <10?"0"+mm:mm);
			var dd=date.getDate();
			dd=(dd <10?"0"+dd:dd);
			var sysdate=date.getFullYear()+mm+dd;		
			document.all.aae030.value=sysdate;
		});**/
</script>
</odin:form>
</odin:base>
</body>
</html>

