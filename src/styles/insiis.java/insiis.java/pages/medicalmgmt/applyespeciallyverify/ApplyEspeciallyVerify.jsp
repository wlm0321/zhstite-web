<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="ApplyEspeciallyVerify.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/applyespeciallyreverify/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="aaz107"/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>	
<table width="98%">
<tr>
  <td>
	<odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicPeopleInfoSimple inputWidth="160"/>
			     <td>
			        <table>
			          <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="9" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="9" onkeydown="doTab(this)" onblur="doAae031(this)"/>
					  </tr>
			        </table>
			     </td>
			     <odin:select property="eaz005" label="审核标" codeType="EAZ005" size="20"/>
			   </tr>
			   <tr>
			     <odin:select property="akb020" codeType="AKB020" label="医疗机构" />
			     <td><table>
                 	<tr>             
		                 <td align="right"><odin:button text="查询(<U>Q</U>)" handler ="getInfo" /></td>
                 	</tr>
                 </table></td>
			   </tr>			   
			</table>
		</odin:groupBox> 
   </td>
</tr>	
</table>	
		<odin:gridSelectColJs name="eaz005" codeType="EAZ005"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akb020" codeType="AKB020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz012" codeType="EKZ037" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>		
		<odin:editgrid  property="grid" width="768" height="300" autoFill="false" title="非常规病人申请记录" collapsible="false" bbarId="pagetoolbar">
		 <odin:gridDataModel>
		  <odin:gridDataCol name="eaz008"/>
		  <odin:gridDataCol name="ekz003"/>
		  <odin:gridDataCol name="eaz005"/>
		  <odin:gridDataCol name="eaz012"/>
		  <odin:gridDataCol name="akb020" />
		  <odin:gridDataCol name="eac001"/>
		  <odin:gridDataCol name="aac003"/>   
		  <odin:gridDataCol name="aac004"/>
		  <odin:gridDataCol name="akc021"/>
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031"/>
		  <odin:gridDataCol name="eke052"/>
		  <odin:gridDataCol name="akc264" type="float" />
		  <odin:gridDataCol name="eke060" type="float" />
		  <odin:gridDataCol name="ake051" type="float" /> 
		  <odin:gridDataCol name="ake039" type="float" />
		  <odin:gridDataCol name="eke074" type="float" />  
		  <odin:gridDataCol name="cdefy" type="float" />
		  <odin:gridDataCol name="ake024"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  dataIndex="eaz008" hidden="true" width="60"/>
		  <odin:gridColumn  dataIndex="ekz003" hidden="true" width="60"/>
		  <odin:gridColumn  id="yes" header="审核标志"  dataIndex="eaz005" editor="select" width="80" codeType="EAZ005" edited="false"/>
		  <odin:gridColumn  header="超定额类别"  dataIndex="eaz012" width="80" editor="select" codeType="EKZ037"/>
		  <odin:gridColumn  header="医疗机构"  dataIndex="akb020" width="100" editor="select" codeType="AKB020"/>	
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
	  	  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80" codeType="AAC003" editor="select" edited="false"/>
	  	  <odin:gridColumn  header="性别" dataIndex="aac004" width="80" codeType="AAC004" editor="select" edited="false"/>
	  	  <odin:gridColumn  header="人员性质" dataIndex="akc021" width="80" codeType="AKC021" editor="select" edited="false"/>
		  <odin:gridColumn  header="住院日期" dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="出院日期"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="住院天数"  dataIndex="eke052" width="80"/>
		  <odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
		  <odin:gridColumn  header="乙类自负"  dataIndex="eke060" width="80"/>
		  <odin:gridColumn  header="自费费用"  dataIndex="ake051" width="80"/>
		  <odin:gridColumn  header="统筹支付"  dataIndex="ake039" width="80"/>
		  <odin:gridColumn  header="统筹定额标准" dataIndex="eke074" width="80"/>
		  <odin:gridColumn  header="超定额费用"  dataIndex="cdefy" width="80"/>
		  <odin:gridColumn  header="住院诊断" dataIndex="ake024"  width="100" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
		</odin:griddata>		
		</odin:editgrid> 
</odin:form>
<script>
	Ext.onReady(function(){
    	var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		document.all.ake010_end.value=sysdate;
		odin.setSelectValue("eaz005","0");
	});
</script>
</odin:base>
</body>
</html>

