<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%
	String aac001 = request.getParameter("aac001");
	String hkc001 = request.getParameter("hkc001");
	String flag = request.getParameter("flag");
%>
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
<style type="text/css">
.redbackgroundcolor {
	background-color: #EE0000;
}
.bluebackgroundcolor {
	background-color: #0000EE;
}
.yellowbackgroundcolor {
	background-color: #FFFF00;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政医疗救助报销</title>
<odin:head/>
<script type="text/javascript" src="CivilMedClaimsInfo.js"></script>
<script type="text/javascript" src="takePersonStub.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
<script type="text/javascript" src="checkFamilyInfoStub.js"></script>
<script type="text/javascript" src="getElementsStub.js"></script>
<script type="text/javascript" src="getUserAreaListStub.js"></script>
<script type="text/javascript" src="takeMedExpensesStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:tab id="tab" width="100%" height="1000" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="操作日志" id="tab2"></odin:tabItem>
       <odin:tabItem title="家庭成员信息" id="tab3" />
       <odin:tabItem title="发放明细查询" id="tab4" isLast="true"></odin:tabItem>
   </odin:tabModel>
<odin:tabCont itemIndex="tab1" className="tab1">
<div id="one">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<!--<odin:opLogButtonForToolBar/>-->
	<odin:buttonForToolBar  text="查询" handler="query"/>
	<odin:buttonForToolBar  text="保存" handler="save" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<!--<tags:CivilInfo  onPersonSelected="selectquery" onPersonCleared="doReset"/>-->
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/civilmedical/civilmedclaimsaudit/SaveAction.do?method=save" method="post">
<div>
	<odin:groupBox title="查询条件">
	<div id="div_cx">
	<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010S" label="开始时间"   onkeydown="doTab(this)" onblur="doTime(this)" />
			<odin:dateEdit property="ake010E" label="结束时间" onkeydown="doTab(this)" onblur="doAke010(this)" colspan="2"/>
			<odin:textEdit property="bxzq" label="报销周期" maxlength="50" readonly="true"/>
		</tr>
		<tr>
			<odin:select property="jcbxbz" label="报销标准" data="['0','不检测'],['1','检测']" value="1" readonly="true" editor="false" onchange="changeJcbxbz"></odin:select>
		</tr>
	</table>	
	</div>
	</odin:groupBox>
	<odin:groupBox title="银行信息">
	<div id="div_yh">
	<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:textEdit property="hkc200" label="银行卡开户人姓名"></odin:textEdit>	
			<odin:select property="aae008" label="发放银行" editor="false" filter=" aaa102 in('1000','3000','5000','6000','7000','2010','2020','4000','8000','9000','9100','9200')" codeType="AAE008"></odin:select>
			<odin:textEdit property="aae010" label="银行账号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="hkc301" label="银行卡开户人身份证"></odin:textEdit>
		</tr>
	</table>	
	</div>
	</odin:groupBox>
	<odin:groupBox title="审批">
	<div id="div_sp">
	<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:select property="hkc053" codeType="HKC053" label="审核结果" filter=" aaa102 in('1','3') " required="true"></odin:select>
			<odin:numberEdit property="expcal" label="应报金额" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="expsum" label="实报金额" readonly="false"></odin:numberEdit>
		</tr>
		<tr>
			<odin:textarea property="hkc052_ls" label="审核意见&nbsp;&nbsp;" colspan="4"  rows="2" cols="77" required="true"></odin:textarea>
			<odin:textarea property="xgyy" label="修改原因&nbsp;&nbsp;" colspan="2"  rows="2" cols="27" required="false"></odin:textarea>
		</tr>
	</table>	
	</div>
	</odin:groupBox>
	<!-- 
	<odin:groupBoxNew contentEl="div_sp" property="mygroupBox_sp" title="审批" collapsible="false"></odin:groupBoxNew>
	<odin:groupBoxNew contentEl="div_cx" property="mygroupBox_cx" title="查询条件" collapsible="false" collapsed="false"></odin:groupBoxNew>
 	<odin:groupBoxNew contentEl="div_yh" property="mygroupBox_yh" title="银行信息" collapsible="false" collapsed="false"></odin:groupBoxNew>
 	 -->
 <odin:toolBar property="myToolBarExp">
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=red>■</font>红色:已经报销费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=yellow>■</font>黄色:上报未选费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=blue>■</font>蓝色:审批期间新增"></odin:textForToolBar>
  <odin:fill></odin:fill>		
  <odin:separator />
 <odin:buttonForToolBar text="导出" handler="expMedExpenses" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>  
	<odin:editgrid property="gridexp" topBarId="myToolBarExp" title="费用明细信息" width="779" height="300" counting="true" grouping="true" groupCol="aac003" autoFill="false" afteredit="tjbxje">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae044"/>
		<odin:gridDataCol name="ekb065"/>
		<odin:gridDataCol name="bxbl"/>
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexp" editor="checkbox" checkBoxClick="checksum" checkBoxSelectAllClick="checksumall" edited="true"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum" summaryRenderer="screeningSumRender" edited="false"/>   
		<odin:gridColumn  header="报销比例"  dataIndex="bxbl" width="80" editor="number" decimalPrecision="2" maxLength="4" maxValue="1" minValue="0" required="false" edited="true"/>
		<odin:gridColumn  header="人员医疗结算时间ID" dataIndex="aaz308" hidden="true" width="100"/> 
		<odin:gridColumn  header="人员医疗结算ID" dataIndex="aaz216" hidden="true" width="100"/> 
		<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="100"/> 
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz217" hidden="true" width="100"/> 
		<odin:gridColumn  header="明细分类" dataIndex="expcla" hidden="true" width="100"/> 
    	<odin:gridColumn  header="费用结算时间" dataIndex="akc194"  isLast="true" width="150"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
</div>
<div style="overflow: hidden; width:10px; height:1px;">
<odin:groupBox title="查询条件">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:hidden property="eae031"/>
		<odin:select property="aab301" label="所属区" filter=" aaa102 in('330402','330403','330411') "  codeType="AAB301" onchange="setAreaEAB009"></odin:select>
		<odin:select property="eab009" label="镇/街道" codeType="EAB009" filter=" aaa102 not in('102','104','106','107','203') " onchange="setAreaEAB030"/>
		<odin:select property="eab030" label="村/社区" codeType="EAB030" onchange="filterChange"/>
	</tr>
	<tr>
		<odin:select property="hkc013" label="家庭户口" codeType="HKC013" onchange="filterChange" editor="false"></odin:select>
		<odin:select property="hkc010" label="家庭类别" codeType="HKC010" onchange="filterChange" editor="false"></odin:select>
		<odin:select property="hkc012" label="低保类型" codeType="HKC012" onchange="filterChange" editor="false"></odin:select>
	</tr>
	<tr>
		<odin:select property="jzlb" label="救助类别" data="['0','低保'],['1','边缘户']" editor="false" onchange="filterChange"/>
		<odin:select property="hkc009" label="申请类型" codeType="HKC009" editor="false" onchange="filterChange"/>
		<odin:select property="hkc028" label="健康状况" codeType="HKC028" onchange="filterChange" />
	</tr>
	<tr>
		<odin:select property="hkc015" label="困难类型" codeType="HKC015" onchange="filterChange" editor="false"/>
		<odin:select property="hkc187" label="是否集中供养" codeType="HKC187" editor="false" onchange="filterChange"></odin:select>
		
	</tr>
</table>	
</odin:groupBox>
<odin:groupBox title="添加条件">
	<div>
		<table width="613" border="0" cellpadding="2" cellspacing="1" id="SignFrameHead" >
		    <tr id="trHeader">
		      <td bgcolor="#D1DFF0" width=32 style='text-align:center;'>序号</td>
		      <td bgcolor="#D1DFF0" width=110 style='text-align:center;'>查询条件</td>
		      <td bgcolor="#D1DFF0" width=110 style='text-align:center;'>操作符</td>
		      <td bgcolor="#D1DFF0" width=110 style='text-align:center;'>查询值</td>
		      <td bgcolor="#D1DFF0" width=64 style='text-align:center;'>逻辑符</td>
		      <td bgcolor="#D1DFF0" width=40>&nbsp;</td>
		    </tr>
		</table>
	</div>
	<div style="overflow-x:hidden;overflow-y:scroll;width:100%;height:90px;">
		<table width="613" border="0" cellpadding="2" cellspacing="1" id="SignFrame" >
		    <tr id="trHeader">
		    </tr>
		</table>
	</div>
	<div>
		<input type="button" name="Submit" value="添加查询条件" onclick="AddSignRow()" />
		<input type="button" name="Submit2" value="清空查询条件" onclick="ClearAllSign()" />
		<input name='txtTRLastIndex' type='hidden' id='txtTRLastIndex' value="1" />
	</div>
	<div style="overflow: hidden; width:10px; height:1px;">
		<input name='txtSql1' id='txtSql1' type='text' size='100' />
		<input name='txtSql2' id='txtSql2' type='text' size='100' />
		<input name='txtSql3' id='txtSql3' type='text' size='100' />
	</div>
</odin:groupBox>
</div>
<odin:hidden property="filter"/>
<odin:hidden property="flag"/>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="eac001"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="hkc001_hkc1"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="hkc052"/><!--  审批意见  -->
<odin:hidden property="cmflag" value="1"/><!--  是否检测报销标准  -->
<odin:hidden property="bxzqflag" value="0"/><!--  报销周期 0:为获取;1:已获取  -->
<odin:hidden property="bxzq_S" value="0"/><!--  报销周期开始  -->
<odin:hidden property="bxzq_E" value="0"/><!--  报销周期结束  -->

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
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar" title="低保人员信息" width="779" height="180" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" rowDbClick="doquery">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae100"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc188"/>
	  <odin:gridDataCol name="aab301"/>
	  <odin:gridDataCol name="eab009"/>
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="aae006"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="hkc009"/> 
	  <odin:gridDataCol name="hkc013"/>
	  <odin:gridDataCol name="hkc010"/>
	  <odin:gridDataCol name="hkc014"/>
	  <odin:gridDataCol name="hkc176"/>
	  <odin:gridDataCol name="hkc178"/>
	  <odin:gridDataCol name="eac061"/>
	  <odin:gridDataCol name="hkc077"/>
	  <odin:gridDataCol name="hkc093"/>
	  <odin:gridDataCol name="hkc021"/>
	  <odin:gridDataCol name="aae008"/>
	  <odin:gridDataCol name="aae010"/>
	  <odin:gridDataCol name="hkc200"/>
	  <odin:gridDataCol name="hkc301"/> 
	  <odin:gridDataCol name="hkc321"/> 
	  <odin:gridDataCol name="hkc322" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="状态" width="50" edited="false" dataIndex="aae100" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="50" edited="true" dataIndex="aae135" />
  	  <odin:gridColumn  header="低保证号" width="50" edited="false" dataIndex="hkc188" />
  	  <odin:gridColumn  header="区" width="60" edited="false" dataIndex="aab301" editor="select" codeType="AAB301"/>
  	  <odin:gridColumn  header="镇街道" width="60" edited="false" dataIndex="eab009" editor="select" codeType="EAB009"/>
  	  <odin:gridColumn  header="村社区" width="60" edited="false" dataIndex="eab030" editor="select" codeType="EAB030"/>
  	  <odin:gridColumn  header="住址"   width="150" dataIndex="aae006" edited="false"  edited="false"/>
  	  <odin:gridColumn  header="opseno" hidden="true" width="70" edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true" width="50"  dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="申请类别"   width="60" codeType="HKC009"  dataIndex="hkc009" edited="false" editor="select"/>
	  <odin:gridColumn  header="家庭户口"  width="60" codeType="HKC013" dataIndex="hkc013" editor="select" edited="false"/>
	  <odin:gridColumn  header="家庭类别"   width="70" dataIndex="hkc010" edited="false" codeType="HKC010" editor="select" edited="false"/>
	  <odin:gridColumn  header="家庭总人口"   width="70" dataIndex="hkc014" edited="false"  edited="false"/>
	  <odin:gridColumn  header="享受待遇人数"   width="80" dataIndex="hkc176" edited="false"   edited="false"/>
	  <odin:gridColumn  header="初次享受待遇时间"   width="90" dataIndex="hkc178" edited="false"  edited="false"/>
	  <odin:gridColumn  header="注销时间"   width="90" dataIndex="eac061" edited="false"  edited="false"/>
	  <odin:gridColumn  header="救助总金额"  width="70"  dataIndex="hkc077"  edited="false" />
	  <odin:gridColumn  header="家庭合计收入"  width="70"  dataIndex="hkc093"  edited="false" />
	  <odin:gridColumn  header="致贫原因"  width="500"  dataIndex="hkc021"  edited="false" />
	  <odin:gridColumn  header="发放银行"   width="80" dataIndex="aae008" editor="select" codeType="AAE008" edited="false"  edited="false"/>
	  <odin:gridColumn  header="银行账号"   width="150" dataIndex="aae010" edited="false"  edited="false" />
	  <odin:gridColumn  header="银行开户卡名称"   width="80" dataIndex="hkc200"  edited="false"  edited="false"/>
	  <odin:gridColumn  header="银行卡开户身份证"   width="150" dataIndex="hkc301" edited="false"  edited="false"/>
	  <odin:gridColumn  header="用电户号"   width="90" dataIndex="hkc321" edited="false"  edited="false"/>
	  <odin:gridColumn  header="用电户名"   width="100" dataIndex="hkc322" edited="false"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>
<odin:groupBox title="人员列表数据统计">
	<table>
		<tr>
			<odin:numberEdit property="hkc014" label="家庭总人口" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc176" label="享受待遇人数" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc077" label="救助总金额" readonly="true"></odin:numberEdit>
		</tr>
	</table>
</odin:groupBox>

<tags:SysParam/>
<odin:gridSelectColJs name="lbrackrt" codeType="LBRACKET" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="rbracket" codeType="RBRACKET" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="operator" codeType="OPERATOR" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="logic" codeType="LOGIC" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="field" codeType="FIELD" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="ALA040" codeType="ALA040" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="ALC060" codeType="ALC060" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAC004" codeType="AAC004" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAA152" codeType="AAA152" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAA154" codeType="AAA154" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AIC161" codeType="AIC161" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAE028" codeType="EAE028" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAC049" codeType="EAC049" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAE035" codeType="EAE035" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE116" codeType="AAE116" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="EAE003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="EIC081" codeType="EIC081" ></odin:gridSelectColJs>
</odin:form>
</div>
</odin:tabCont >
<odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
</odin:tabCont>
<odin:tabCont itemIndex="tab3" className="">
      <table>
      <tr><td><iframe frameborder='0' id="iframe" width='780' height='750'></iframe></td></tr>
      </table>
</odin:tabCont>
<odin:hidden property="oldaac001"/>

<odin:editgrid property="grid2" applyTo="gridDiv_grid2" width="786" height="556" autoFill="true" sm="row"  rowDbClick="getChangeInfo" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="title"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae012" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="opseno" hidden="true"  edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true"   dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="业务名称"   width="140"  dataIndex="title" edited="false"/>
	  <odin:gridColumn  header="aae011" hidden="true"  dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办人"   width="70" dataIndex="aae012" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间"  width="130"  dataIndex="aae217"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>		
</odin:editgrid>
<odin:tabCont itemIndex="tab4" className="">
      <table>
			<tr>
				<odin:dateEdit property="bgAae002" label="年月" format="Ym" />
				<td><div>—</div></td>
				<odin:dateEdit property="edAae002" label="-" format="Ym" />
				<td width="40"></td>
				<td><odin:button text="查询" handler="query2"/></td>
			</tr>
		</table>
		<odin:toolBar property="myToolBar4">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo2" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
		<odin:window src="/pages/civilmgmt/allaroundquery/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin2" height="160"></odin:window>
		<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>   
		<odin:gridWithPagingTool property="historyMonthPayInfo"
			topToolBar="myToolBar4" title="查询结果" url="/common/pageQueryAction.do?method=query" isFirstLoadData="false"
			autoFill="false"  width="768" height="350" counting="true" rowDbClick="doDbClick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz047" />
				<odin:gridDataCol name="aae002" />
				<odin:gridDataCol name="eac046" />
				<odin:gridDataCol name="aae145" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae010" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="" dataIndex="eaz047" hidden="true" />
				<odin:gridColumn header="年月" dataIndex="aae002" width="60"
					align="center" />
				<odin:gridColumn header="支付总额" dataIndex="eac046" width="70"
					align="center" />
				<odin:gridColumn header="支付方式" dataIndex="aae145" codeType="AAE145"
					editor="select" edited="false" width="100" align="center" />
				<odin:gridColumn header="发放银行" dataIndex="aae008" codeType="AAE008"
					editor="select" edited="false" width="100" align="center" />
				<odin:gridColumn header="银行帐号" dataIndex="aae010" width="150"
					align="center" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:tabCont>

</odin:tab>
<script>
	Ext.onReady(function(){
		getSelectElements("HKCXTJ","","1");
		getUserArea();
		setDate();
		MDParam = window.dialogArguments;
		document.all.aac001.value = '<%=aac001%>';
		document.all.hkc001.value = '<%=hkc001%>';
		document.all.flag.value = '<%=flag%>';
		query();
	});
</script>
</odin:base>
</body>
</html>


