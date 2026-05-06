<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	//System.out.println(userid);
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
	var userid="<%=userid%>";
	window.onload=function(){
	 /****************************
	 * 作者：q821424508@sina.com *
	 * 时间：2012-08-20 *
	 * version：2.0 *
	 * *
	 ****************************/
	 document.getElementsByTagName("body")[0].onkeydown =function(){
		 //获取事件对象
		 var event = window.event || arguments[0];
		 if(event.keyCode==8){//判断按键为backSpace键  
			 //获取按键按下时光标做指向的element  
			 var elem = event.srcElement || event.currentTarget;
			 //判断是否需要阻止按下键盘的事件默认传递   
			 var name = elem.nodeName;
			 if(name!='INPUT' && name!='TEXTAREA'){
			 return _stopIt(event);
		 }
		 var type_e = elem.type.toUpperCase();
		 if(name=='INPUT' && (type_e!='TEXT' && type_e!='TEXTAREA' && type_e!='PASSWORD' && type_e!='FILE')){
			 return _stopIt(event);
		 }
		 if(name=='INPUT' && (elem.readOnly==true || elem.disabled ==true)){
			 return _stopIt(event);
		 }
		 }
	 }
 }
function _stopIt(e){
	if(e.returnValue){
		e.returnValue = false ;
	}
	if(e.preventDefault ){
		e.preventDefault();
	}
	return false;
}
</script>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政低保标准维护</title>
<odin:head/>
<script type="text/javascript" src="CivilStandardUpdate.js"></script>
<script type="text/javascript" src="getStandardStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
	<odin:base>
	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
		<odin:buttonForToolBar text="查询" handler="query" />
		<odin:buttonForToolBar text="保存" handler="save" isLast="true"/>
	</odin:toolBar>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
	<odin:form action="/com/insigma/siis/local/module/civilmgmt/civilstandardupdate/SaveAction.do?method=save" method="post">
	
	<odin:groupBox title="待遇调整设置">
	<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>             
			<odin:hidden property="hkc182_new"/>
			<odin:hidden property="hkc183_new"/>
			<odin:numberEdit property="hkc182_set" label="城镇新标设置" decimalPrecision="2" maxlength="10" required="true" onchange="chk_hkc182_set()"></odin:numberEdit>
			<odin:numberEdit property="hkc183_set" label="农村新标设置" decimalPrecision="2" maxlength="10" required="true" onchange="chk_hkc183_set()"></odin:numberEdit>
			<odin:dateEdit property="eaa021" label="启用年月" format="Ym" required="true"></odin:dateEdit>
		</tr>
	</table>	
	</odin:groupBox>
	
	<odin:toolBar property="myToolBar">
	 			<odin:fill></odin:fill>		
	 			<odin:separator />
	 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
			</odin:toolBar>	
	<odin:editgrid property="grid" topBarId="myToolBar" bbarId="pagetoolbar" width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="eaa021"/>
		  <odin:gridDataCol name="eaa023_cz"/>
		  <odin:gridDataCol name="eaa023_nc" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="启用年月"  width="80" dataIndex="eaa021"  edited="false"/>
		  <odin:gridColumn  header="城镇低保标准"   width="80" dataIndex="eaa023_cz" edited="false"/>
		  <odin:gridColumn  header="农村低保标准"   width="80" dataIndex="eaa023_nc" edited="false" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
	
	<script>
		Ext.onReady(function(){
			getCivilStandard();
		});
	</script>
	
	</odin:form>
	</odin:base>
</body>
</html>

