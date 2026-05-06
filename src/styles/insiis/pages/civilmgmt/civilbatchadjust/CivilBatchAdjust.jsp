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
<title>民政低保人员标准调整</title>
<odin:head/>
<script type="text/javascript" src="CivilBatchAdjust.js"></script>
<script type="text/javascript" src="getUserAreaListStub.js"></script>
<script type="text/javascript" src="getStandardStub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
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
	<odin:buttonForToolBar text="计算" handler="query" />
	<odin:buttonForToolBar text="保存" handler="save" isLast="true"/>
</odin:toolBar>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/civilbatchadjust/SaveAction.do?method=save" method="post">
<odin:groupBox title="待遇调整条件">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="execSql"/>
		<odin:select property="aab301" label="所属区" codeType="AAB301" filter=" aaa102 in('330402','330403','330411') " editor="false" onchange="setAreaEAB009"></odin:select>
		<odin:select property="eab009" label="镇/街道" codeType="EAB009" editor="false" filter=" aaa102 not in('102','104','106','107','203') " onchange="setAreaEAB030"></odin:select>
		<odin:select property="eab030" label="村/社区" codeType="EAB030" editor="false" onchange="onchangeFilter"></odin:select>
	</tr>
	<tr>
		<odin:textEdit property="hkc182_new" label="城镇低保标准" maxlength="20" readonly="true"/>
		<odin:textEdit property="hkc183_new" label="农村低保标准" maxlength="20" readonly="true"/>
		<odin:select property="hkc179flag" label="孤儿调整" codeType="HKC179FLAG" editor="false" onchange=""></odin:select>
	</tr>
	<tr>
		<odin:numberEdit property="hkc182_set" label="城镇新标设置" decimalPrecision="2" maxlength="10" onchange="chk_hkc182_set()"></odin:numberEdit>
		<odin:numberEdit property="hkc183_set" label="农村新标设置" decimalPrecision="2" maxlength="10" onchange="chk_hkc183_set()"></odin:numberEdit>
		<odin:select property="hkc010flag" label="家庭类别调整" codeType="HKC010FLAG" editor="false" onchange=""></odin:select>
	</tr>
	<tr>
		<td colspan="2">
			<table>
			
				<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
				<td><odin:checkbox property="nFlag" label="只显示变动数据" onclick="checkFlag()" ></odin:checkbox></td>
			</table>
		</td>
	</tr>
</table>	
</odin:groupBox>

<odin:hidden property="filter"/>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="hkc009" codeType="HKC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc013" codeType="HKC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc010" codeType="HKC010" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>    
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
<odin:editgrid property="grid" topBarId="myToolBar" bbarId="pagetoolbar" width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/> 
	  <odin:gridDataCol name="aab301"/>
	  <odin:gridDataCol name="eab009"/>
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc009"/> 
	  <odin:gridDataCol name="hkc010"/>
	  <odin:gridDataCol name="hkc014"/>
	  <odin:gridDataCol name="hkc176"/>
	  <odin:gridDataCol name="hkc179"/>
	  <odin:gridDataCol name="hkc180"/>
	  <odin:gridDataCol name="hkc181"/>
	  <odin:gridDataCol name="hkc077_old"/>
	  <odin:gridDataCol name="hkc077"/>
	  <odin:gridDataCol name="hkc182"/>
	  <odin:gridDataCol name="hkc183" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="区" width="60" edited="false" dataIndex="aab301" editor="select" codeType="AAB301"/>
  	  <odin:gridColumn  header="镇街道" width="60" edited="false" dataIndex="eab009" editor="select" codeType="EAB009"/>
  	  <odin:gridColumn  header="村社区" width="60" edited="false" dataIndex="eab030" editor="select" codeType="EAB030"/>
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="50" edited="false" dataIndex="aae135" />
	  <odin:gridColumn  header="申请类别"   width="60" codeType="HKC009"  dataIndex="hkc009" edited="false" editor="select"/>
	  <odin:gridColumn  header="家庭类别"   width="80" codeType="HKC010"  dataIndex="hkc010" edited="false" editor="select"/>
	  <odin:gridColumn  header="家庭总人数"   width="80" dataIndex="hkc014" edited="false"/>
	  <odin:gridColumn  header="享受待遇人数"   width="80" dataIndex="hkc176" edited="false"/>
	  <odin:gridColumn  header="孤儿人数"   width="80" dataIndex="hkc179" edited="false"/>
	  <odin:gridColumn  header="城镇人数"   width="80" dataIndex="hkc180" edited="false"/>
	  <odin:gridColumn  header="农村人数"   width="80" dataIndex="hkc181" edited="false"/>
	  <odin:gridColumn  header="调整前待遇金额"   width="80" dataIndex="hkc077_old" edited="false"/>
	  <odin:gridColumn  header="调整后待遇金额"  width="80" dataIndex="hkc077"  edited="false"/>
	  <odin:gridColumn  header="原城镇低保标准"   width="80" dataIndex="hkc182" edited="false"/>
	  <odin:gridColumn  header="原农村低保标准"   width="80" dataIndex="hkc183" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:editgrid>
<odin:groupBox title="待遇调整统计">
	<table>
		<tr>
			<odin:numberEdit property="hkc014" label="调整人数" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc176" label="调整总金额" readonly="true"></odin:numberEdit>
			<odin:hidden property="hkc077"/>
		</tr>
	</table>
</odin:groupBox>
<script>
	Ext.onReady(function(){
		getUserArea();
		getCivilStandard();
	});
</script>
</odin:form>
</odin:base>
</body>
</html>


