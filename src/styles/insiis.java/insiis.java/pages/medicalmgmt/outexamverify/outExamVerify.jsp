<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基本医疗体检审核</title>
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
<script type="text/javascript" src="outExamVerify.js"></script>
<script type="text/javascript" src="retiredQueryStub.js"></script>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/outexamverify/RetiredSaveAction.do?method=retiredSave">
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
	        <tr>	
		     <odin:textEdit property="eke054" label="年度" required="true" size ="17"/>
		  	 <odin:dateEdit property="aae015beg" label="审核时间" size ="19"/>
			 <odin:dateEdit property="aae015end" label="至" onblur="doAae015end(this)" size ="19"/>
		     <odin:select property="eaz002" codeType="eaz002" label="审核状态" required="true"  size ="17"/> 			    					   		
		 </tr>
		 <tr>
		    <tags:BasicPeopleInfoSimple inputWidth="140"/>
		    <odin:select property="akc021" label="人员类别" codeType="akc021" filter="aaa102 in ('20','99') "  size="16"/> 
   			<odin:select property="eaz051" codeType="EAZ051" label="账号"  value="1" required="true" size="16" />
 			<td align="left" colspan="1"><td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		    <odin:hidden property="eke084"/>
 		    <odin:hidden property="aac003"/>
   			<odin:hidden property="aae135"/>
   		 
   			
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
<odin:hidden property="flag" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>
<odin:gridSelectColJs name="aae016" codeType="AAE016"/>
<odin:gridSelectColJs name="eaz051" codeType="EAZ051"/>
<odin:gridSelectColJs name="aae116" codeType="AAE116"/>
<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="体检费发放信息">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="check"/>
    <odin:gridDataCol name="eac001"/>
    <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aab004"/>
    <odin:gridDataCol name="akc021"/>
    <odin:gridDataCol name="eke083"/>
    <odin:gridDataCol name="aae116"/>
    <odin:gridDataCol name="aae008"/>
    <odin:gridDataCol name="aae009"/>
    <odin:gridDataCol name="aae010"/>
    <odin:gridDataCol name="eke084"/>
    <odin:gridDataCol name="aaz308"/>
    <odin:gridDataCol name="aac001"/>
    <odin:gridDataCol name="aaz002"/>
    <odin:gridDataCol name="aae015"/>   
    <odin:gridDataCol name="aae016"/>   
    <odin:gridDataCol name="aaz159" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
   <odin:gridColumn  header="aaz002" dataIndex="aaz002" hidden="true" width="100"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001"   edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>   
  <odin:gridColumn  header="应发体检费" dataIndex="eke083"  width="80"/>
  <odin:gridColumn  header="审核状态" dataIndex="aae016" editor="select" edited="false" width="80" />
  <odin:gridColumn header="养老状态" dataIndex="aae116" editor="select"  codeType="AAE116" width="80"/>
  <odin:gridColumn header="账号类型" dataIndex="eaz051"  editor="select"  codeType="EAZ051"  width="80"/>
  <odin:gridColumn header="开户银行" dataIndex="aae008"  width="100"/>
  <odin:gridColumn header="账户户名" dataIndex="aae009"  width="60"/>
  <odin:gridColumn header="银行帐号" dataIndex="aae010"  width="150"/>
  <odin:gridColumn  header="审核时间" dataIndex="aae015" width="120" /> 
  <odin:gridColumn  header="单位" dataIndex="aab004"  width="180"/>
  <odin:gridColumn  header="人员事件ID" dataIndex="aaz308"  hidden="true" />
  <odin:gridColumn  header="人员ID" dataIndex="aac001"  hidden="true" />
  <odin:gridColumn  header="发放方式" dataIndex="eke084" editor = "select" edited="false" width="120"/>
   <odin:gridColumn  header="待遇类别" dataIndex="akc021" editor = "select" edited="false" width="105"/>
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
<script>
	Ext.onReady(function(){
		odin.setSelectValue("eaz002","0");	
		var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;  
        document.all.eke054.value =data[0].aae001;
	});
</script>
</odin:base>
</body>
</html>

