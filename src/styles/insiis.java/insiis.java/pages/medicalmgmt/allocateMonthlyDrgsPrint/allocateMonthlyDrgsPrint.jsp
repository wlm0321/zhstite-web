<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点机构拨付单打印</title>
<odin:head />
</head>

<body>
<odin:base>
 
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateMonthlyDrgsPrint.js"></script>
<script type="text/javascript" src="divideIntoGroupsByAaz107Stub.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

 <odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="大病无忧拨付单打印(<U>P</U>)"  handler="easyprint" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar  text="大病保险拨付单打印(<U>P</U>)"  handler="seriousprint" iconCls="iconToolBarBtnSave"/>
	<odin:separator />	
	<odin:buttonForToolBar  text="全部定点机构打印(<U>P</U>)"  handler="allprintnew" iconCls="iconToolBarBtnSave"/>
	<odin:separator />	
	<odin:buttonForToolBar  text="批量打印(<U>P</U>)"  handler="doSaveallnew" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="打印(<U>P</U>)"  handler="doSavenew" iconCls="iconToolBarBtnSave"/>
	 <odin:separator />
	 <odin:buttonForToolBar  text="装订目录打印(<U>P</U>)"  handler="listprint" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
       <odin:dateEdit property="ake056_bg" label="月结算经办开始日期" size="15"  onkeydown="doTab(this)" onblur="doTime(this)" />
       <odin:dateEdit property="ake056_ed" label="月结算经办结束日期" size="15"   onkeydown="doTab(this)" onblur="doAae031(this)" />		
	  <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="28" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td colspan="3"><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	  <odin:hidden property="akb020" /> 
	 <odin:hidden property="aaz107" />
	  
   </tr>
   <tr>	
   <odin:select property="eae020" label="险种"  data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value='20'   size="15">  </odin:select>
   <td colspan="2">
   <table>
 	  <odin:textEdit property="bfny" label="拨付时间" maxlength="8" size="10"></odin:textEdit>  
 	  <odin:textEdit property="bfny2" label="—" maxlength="8" size="10"></odin:textEdit>  
	</table>
	</td>
		<odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false"  size="15"   ></odin:select>  
	<td width="60" align="right">
	</tr>
	<tr>	
		<odin:select property="akb022" codeType="AKB022" label="异地类型" filter="aaa102 in('1','4','5','6')" 
	  			editor="false" value="1" size="15"/>
		<odin:textEdit  label="经办人"  property="aae011" size="15"  ></odin:textEdit> 
   		<odin:select property="djl001" label="单据联" onchange=""  data="['1','业务联'],['2','定点机构联']" size="15">  </odin:select>
   </tr>
   <tr>
   		<odin:dateEdit property="aae002" label="业务年月" format="Ym" size="15" ></odin:dateEdit>
   		<odin:select property="drgs" data="['0','否'],['1','是']" label="DRGs机构" disabled="false"  size="12"   ></odin:select>  
   	 	<td  align="right" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>    
</table>
</odin:groupBox> 
</td>
</tr>
</table>
 
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="aae011" codeType="aae011"/>
<odin:gridSelectColJs name="eke108" codeType="EAE0201"/>
<odin:toolBar property="myToolBar1">
   <odin:fill></odin:fill> 
   <odin:buttonForToolBar text="导出明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>	
<odin:editgrid  property="grid1" autoFill="false" topBarId="myToolBar1" bbarId="pagetoolbar"  title="已审核月结算信息"   
     url="/common/pageQueryAction.do?method=query"  pageSize="100" width="768" height="400" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
  
  	<odin:gridDataCol name="aaz272" />
   	<odin:gridDataCol name="aka018" />
	<odin:gridDataCol name="aka028" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aaz107" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="akb065" type="float"/>
	<odin:gridDataCol name="ekb009" type="float"/>
	<odin:gridDataCol name="akb079" type="float"/>
	<odin:gridDataCol name="ekb014" type="float"/>
	<odin:gridDataCol name="ekb015" type="float"/>
	<odin:gridDataCol name="ake046" type="float"/>
	<odin:gridDataCol name="akb068" type="float"/>
	<odin:gridDataCol name="ake056" type="float"/>
	<odin:gridDataCol name="ekb001" type="float"/>
	<odin:gridDataCol name="ekb002" type="float"/>
	<odin:gridDataCol name="ekb005" type="float"/> 
	<odin:gridDataCol name="ekb003" type="float"/>
	<odin:gridDataCol name="ekb017" type="float"/> 
	<odin:gridDataCol name="ekb004" type="float"/>
	<odin:gridDataCol name="akb094" type="float"/>
	<odin:gridDataCol name="akb082" type="float"/>
	<odin:gridDataCol name="akb090" type="float"/>
	<odin:gridDataCol name="ekb011" type="float"/>
	<odin:gridDataCol name="akb069" type="float"/>
	<odin:gridDataCol name="ekb020" type="float"/>
    <odin:gridDataCol name="ekb021" type="float"/>
    <odin:gridDataCol name="ekb022" type="float"/>
    <odin:gridDataCol name="ekb023" type="float"/>
    <odin:gridDataCol name="ekb024" type="float"/>
    <odin:gridDataCol name="ekb025" type="float"/>
    <odin:gridDataCol name="ekb026" type="float"/>
    <odin:gridDataCol name="ekb027" type="float"/>
    <odin:gridDataCol name="ekb028" type="float"/>
    <odin:gridDataCol name="ekb029" type="float"/>
    <odin:gridDataCol name="ake056" />
    
    <odin:gridDataCol name="eke108" />
    <odin:gridDataCol name="ekb0361" />
    <odin:gridDataCol name="ekb0341" />
    <odin:gridDataCol name="ekb0161" />
    <odin:gridDataCol name="ekb001a" />
    <odin:gridDataCol name="ekb001b" />
    <odin:gridDataCol name="akb070" />
    <odin:gridDataCol name="akb071" />
	<odin:gridDataCol name="aae011" />
	
	<odin:gridDataCol name="ekb102" type="float"/>
  	<odin:gridDataCol name="ekb103" type="float"/> 
  	<odin:gridDataCol name="ekb104" type="float"/> 
  	<odin:gridDataCol name="ekb105" type="float"/> 
  	<odin:gridDataCol name="ekb106" type="float"/>
  	<odin:gridDataCol name="ekb107" type="float"/>
  	<odin:gridDataCol name="ekb108" type="float"/>
  	
	<odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60" hidden="true"/>
	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false" hidden="true" width="60"/>
	
	<odin:gridColumn  header="险种类型" width="70" dataIndex="eke108" codeType="EAE0201" editor="select"/>
	
	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="160"/>
	<odin:gridColumn  header="定点机构" dataIndex="aaz107" hidden="true" width="160"/>
	<odin:gridColumn  header="经办人" dataIndex="aae011" width="80" codeType="aae011" editor="select" edited="false" />
    <odin:gridColumn  header="经办日期" dataIndex="ake056" width="70"/>
    <odin:gridColumn  header="开始日期" dataIndex="aae030" width="70"/>
    <odin:gridColumn  header="结束日期" dataIndex="aae031" width="70"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊次数" dataIndex="ekb009" width="70"/>
    <odin:gridColumn  header="住院次数" dataIndex="akb079" width="70"/>  
    <odin:gridColumn  header="家庭病床次数" dataIndex="ekb022" width="80"/>  
    <odin:gridColumn  header="规定病次数" dataIndex="ekb021" width="80"/>  
    <odin:gridColumn  header="当年账户" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  header="历年账户" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  header="共济账户" dataIndex="ake046" width="80"/>
    <odin:gridColumn  header="统筹基金" dataIndex="akb068" width="60"/>
    <odin:gridColumn  header="公务员补助" dataIndex="ekb002" width="80"/> 
    <odin:gridColumn  header="单位补助" dataIndex="ekb005" width="80"/>
	<odin:gridColumn  header="二乙基金" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  header="劳模基金" dataIndex="ekb004" width="80"/>
    <odin:gridColumn  header="离休基金" dataIndex="ekb003" width="80"/>

    <odin:gridColumn  header="残保基金" width="80" dataIndex="ekb0361" />
	<odin:gridColumn  header="优抚基金" width="80" dataIndex="ekb0341" />
	<odin:gridColumn  header="民政救助" width="80" dataIndex="ekb0161" />
<!--		注：ekb001 当险种是职工医保或者老办法时 ekb001叫做补充保险 当险种是居民医保时 ekb001叫做大病保险-->
	<odin:gridColumn  header="补充保险" width="80" dataIndex="ekb001" />
	<odin:gridColumn  header="大病保险" width="80" dataIndex="ekb001a" />
    
    <odin:gridColumn  header="社保支付" dataIndex="akb094" width="80"/>
    <odin:gridColumn  header="补充大病" dataIndex="ekb001b" width="100"/>
	<odin:gridColumn  header="审核扣款(明细)" dataIndex="akb069" editor="text" width="100"  />
	<odin:gridColumn  header="审核扣款" dataIndex="ekb020" editor="number" width="100"  />
	<odin:gridColumn  header="扣除定金" dataIndex="ekb028" editor="number" width="100"  />
    <odin:gridColumn  header="暂缓拨付" dataIndex="ekb011" width="80"/>
    <odin:gridColumn  header="支付暂缓拨付款" dataIndex="ekb029" editor="number" width="100"  />
    <odin:gridColumn  header="调整金额" dataIndex="ekb027" width="80"/>
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="诚信金扣款" dataIndex="akb070" width="100"/>
    <odin:gridColumn  header="阳光医保审核扣款" dataIndex="akb071" width="100"/>
    
    <odin:gridColumn  header="DRGS中住院按项目支付额" dataIndex="ekb102" width="80" hidden="true"/>
    <odin:gridColumn  header="DRGS支付额" dataIndex="ekb103" width="80"/> 
    <odin:gridColumn  header="本地追加金额" dataIndex="ekb104" width="80"/> 
    <odin:gridColumn  header="异地追加金额" dataIndex="ekb105" width="80"/> 
    <odin:gridColumn  header="住院未列入DSGS统筹" dataIndex="ekb106" width="120"/>
    <odin:gridColumn  header="住院未列入DSGS基金支出（其他基金）" dataIndex="ekb107" width="80" hidden="true"/>
    <odin:gridColumn  header="异地调整金额" dataIndex="ekb108" width="80"/>
    
	<odin:gridColumn  header="aaz272" dataIndex="aaz272" hidden="true" width="80"/>
	<odin:gridColumn  header="社保实付总额" dataIndex="akc264" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>

<script type="text/javascript">
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
Ext.onReady(function(){
	var date=SysParam.sysdate;
	document.all.ake056_ed.value=date.format('Y-m-d');
	document.all.ake056_bg.value=date. format('Y-m')+"-01";
	var d=new Date(date.format('Y'),(date.format('m')-1),1);
	d.setDate(d.getDate()-1);
	document.all.bfny2.value=d.format('Ymd');	
	document.all.bfny.value=d. format('Ym')+"01";
	
	var filter='';
    if(MDParam.param1=='4'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb022','AKB022',null,filter,true);
		odin.setSelectValue('akb022','4');
		odin.setSelectValue('eae020','20');
	} else {
		filter = "aaa102 in ('1','5','6')";
   		odin.loadDataForSelectStore('akb022','AKB022',null,filter,true);
		odin.setSelectValue('akb022','1');
		odin.setSelectValue('eae020','20');
	}
});

var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



