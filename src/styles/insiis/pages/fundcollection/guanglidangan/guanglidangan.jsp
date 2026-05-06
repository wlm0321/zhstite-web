<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工资档案明细修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="guanglidangan.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<style >
#div1{
	width: 100%;
	height:100%;
	background:blue;  
	filter:alpha(opacity=30);  
	-moz-opacity:0.3; 
	opacity:0.3;  
	z-index:2;
	left:0px;
 	top:0px;
	position:absolute;
}
#div2{
 	position:absolute;
 	left:0px;
 	top:0px;
	z-index:1;
}
#div3{
	
	border-color: blue;
	border-style: solid;
	border-width: 1px;
	background:white;  
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:2;
	left:27%;
	top:20%;
	width: 50%;
	height:40%;
 	position:relative;
	z-index:3;
	text-align: center;
}
.aa{
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:0;
 	position:relative;
	z-index:4;
}
</style>
</head>
<body>

<odin:base>
<div id="div1" style="display:none" >
	
</div>
<div id="div3" style="display:none">
		<br/><br/>
		<label id="l1">参考年度:</label><input type="text" value="2016" id="t1" name="t1" />
		<br/>
		<br/>
		<input type="button" value="确定" onclick="queding()" class="aa"/>
		<input type="button" value="取消" onclick="quxiao()" class="aa"/>
</div>  
<div id="div2">
	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询" handler="search" />
		<odin:buttonForToolBar text="清屏" handler="clear"/>
		<odin:buttonForToolBar text="保存" handler="save" isLast="true" />
	</odin:toolBar>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	<odin:form action="/com/insigma/siis/local/module/fundcollection/guanglidangan/SaveAction.do?method=save" method="post">

<odin:groupBox title="查询条件">
	<table>
		<tr>
			<odin:textEdit property="shijian1" label="时间" value="2015"></odin:textEdit>
			<odin:hidden property="aac001"/>
			<odin:hidden property="aac003"/>
			<odin:hidden property="eac001"/>
			<odin:hidden property="aae135"/>
			<odin:hidden property="rizhi"/>
			<odin:hidden property="ic54date"/>
		</tr>
	</table>
</odin:groupBox>
	</odin:form>
	<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
		 		<odin:buttonForToolBar text="参照其他年月" handler="canzhao"   isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>
	<odin:editgrid  property="grid" topBarId="myToolBar" title="工资明细" height="385" autoFill="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae041" />
			<odin:gridDataCol name="aae042" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aae180" />
			<odin:gridDataCol name="eae026" />
			<odin:gridDataCol name="eic004" />
			<odin:gridDataCol name="aae079" />
			<odin:gridDataCol name="aaa042" />
			<odin:gridDataCol name="aaa041" />
			<odin:gridDataCol name="eac021" />
			<odin:gridDataCol name="eac022" />
			<odin:gridDataCol name="eac023" />
			<odin:gridDataCol name="eac024" />
			<odin:gridDataCol name="eac027" />
			<odin:gridDataCol name="eac028" />
			<odin:gridDataCol name="aae001" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="prseno" />
			<odin:gridDataCol name="aaa027" />
			<odin:gridDataCol name="eaz097" />
			<odin:gridDataCol name="aaa043" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid" dataIndex="check" editor="checkbox" edited="true"/>
			<odin:gridColumn header="缴费工资档案id" width="100" dataIndex="eaz097" hidden="true" edited="false" />
			<odin:gridColumn header="事件ID" width="100" dataIndex="aaz308" hidden="true" edited="false" />
			<odin:gridColumn header="应缴开始时间" width="60" dataIndex="aae041" editor="number" edited="true" />
			<odin:gridColumn header="应缴结束时间" width="60" dataIndex="aae042" editor="number" edited="true"  />
			<odin:gridColumn header="缴费月数" width="50" dataIndex="eac003" editor="number" edited="true"  />
			<odin:gridColumn header="缴费基数" width="50" dataIndex="aae180" editor="number" edited="true"  />
			<odin:gridColumn header="省平均工资" width="50" dataIndex="eae026" editor="number" edited="true"  />
			<odin:gridColumn header="缴费指数" width="59" dataIndex="eic004" editor="number" edited="true" />
			<odin:gridColumn header="到账日期" width="50" dataIndex="aae079" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="prseno" width="100" dataIndex="prseno" hidden="true" edited="false" />
			<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" hidden="true" edited="false" />
			<odin:gridColumn header="单位缴费比例" width="50" dataIndex="aaa042" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="个人缴费比例" width="50" dataIndex="aaa041" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年记账金额小计" width="60" dataIndex="eac021" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年记账金额个人部分" width="60" dataIndex="eac022" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年利息记账金额小计" width="60" dataIndex="eac023" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年利息记账金额个人部分" width="60" dataIndex="eac024" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年未累计储存额" width="60" dataIndex="eac027" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="当年未累计个人储存额" width="60" dataIndex="eac028" hidden="false" editor="number" edited="true" />
			<odin:gridColumn header="年度" width="50" dataIndex="aae001" hidden="false" edited="false" editor="number" edited="true"  />
			<odin:gridColumn header="组织ID" width="100" dataIndex="aaz001" hidden="true" edited="false" />
			<odin:gridColumn header="单位划入个帐比例" width="50" dataIndex="aaa043" hidden="false" edited="true" editor="number" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	</div>
</odin:base>
</body>
</html>



