<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>分解住院等专项监控模块</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="keymonitorhospital.js"></script>
<script type="text/javascript" src="createDataStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

	<odin:groupBox title="查询条件">
		<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<td colspan="3">
				<table>
					<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInf" dispWidth="515" label="参保单位" />
					</tr>
				</table>
				</td>
		</tr>
		<tr>	       
			<td colspan="3">
			<table>
			<tr>			       
				<odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" onblur="oncle(this)"
			    	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
			    	editor="true" tpl="odin.showSelCodeFtl" size="32" label="&nbsp;&nbsp;&nbsp;&nbsp;医院"></odin:select>	
	  		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
				<td colspan="2">
				<table>
				<tr>			       
					<odin:dateEdit property="aae030" label="结算时间" format="Ymd" onkeydown="doChangeDate(this)" onblur="doChangeDate(this)" size="10"  />
					<td nowrap>—</td>
					<odin:dateEdit property="aae031" format="Ymd" onkeydown="doAae031(this)" onblur="doAae031(this)" size="10"/>
				</tr>
				</table>
				</td>
				<odin:select property="eae020" label="险种类型" size="16"  editor="false"
					data="['1','全部'],['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休'],
					  	  ['22','统账'],['33','统账(离休)'],['42','基保'],['43','基保(离休)']" value="1"/>
			</tr>
			</table>
			</td>
		</tr>
		<tr>
		<td colspan="3">
			<table>
			<tr>
				<odin:select property="aka078" label="业务类型" codeType='AKA078' size="12" filter="aaa102 in('2','4')" value="2"/>
				<odin:select property="aka030" label="结算类型" codeType="AKA030" filter="aaa102!='4'" size="12" value="2"/>
	 			<odin:select property="ekz017" label="&nbsp;&nbsp;状态" data="['0','已结算'],['1','在院']" disabled="false" size="12"/>
			</tr>
			</table>
			</td>
		</tr>
	   	<tr>
			<td colspan="3">
			<table>
			<tr>
				<odin:select property="aac004" label="&nbsp;&nbsp;&nbsp;&nbsp;性别" codeType="AAC004" size="12"/>
				<odin:select property="nld" label="&nbsp;&nbsp;年龄段" data="['1','18岁以下'],['2','18岁以上']" size="12"/>
	 			<odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false" size="12"/>
			</tr>
			</table>
			</td>
		</tr>
		<tr>
			<td colspan="3">
			<table>
			<tr>
				<odin:textEdit property="hosinterval" label="住院间隔小于" size="12" />
				<odin:textEdit property="exctimes" label="住院间隔异常次数" size="12" />
				<odin:textEdit property="akc264" label="总金额大于" size="12" />
				<odin:textEdit property="akc2641" label="总金额小于" size="12" />
			</tr>
			</table>
			</td>
		</tr>
		<tr>
			<td colspan="3">
			<table>
			<tr>
				<odin:textEdit property="ylbz" label="医疗补助大于" size="12" />
				<odin:textEdit property="elc007" label="社保支付大于" size="12" />
				<odin:textEdit property="akb067" label="就医次数大于" size="12" />
				<td><odin:button text="查询(<U>Q</U>)" handler ="beforequery" /></td>
			</tr>
			</table>
			</td>
		</tr>
		</table>
			<odin:hidden property="aaz107" />
			<odin:hidden property="aaz216" />
			<odin:hidden property="aae283" />
			<odin:hidden property="aac003" />
			<odin:hidden property="aae135" />
		   	<odin:hidden property="akb020" />
		   	<odin:hidden property="aaz217" />
		   	<odin:hidden property="ake010" />
	</odin:groupBox>
	
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" ></odin:buttonForToolBar> 				
		<odin:separator />
		<odin:buttonForToolBar text="导出报销明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL" isLast="true" ></odin:buttonForToolBar>
	</odin:toolBar>
	<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aka077" codeType="aka077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
	<odin:editgrid property="grihd1" autoFill="false" title="就诊信息查询结果" topBarId="myToolBar1"  
				url="/common/pageQueryAction.do?method=query" sm="row"  bbarId="pagetoolbar"
	            pageSize="200" width="768" height="320" rowDbClick="doDbClick">
		<odin:gridJsonDataModel>
		  	<odin:gridDataCol name="aka077" />
		  	<odin:gridDataCol name="ake010" />
		  	<odin:gridDataCol name="aaz217" />
		  	<odin:gridDataCol name="aaz216" />
		  	<odin:gridDataCol name="eac001" />
		  	<odin:gridDataCol name="eaz025s" /> 
		  	<odin:gridDataCol name="aac003" /> 
		   	<odin:gridDataCol name="aae283" /> 
		   	<odin:gridDataCol name="eae020" /> 
		   	<odin:gridDataCol name="aka130" /> 
		   	<odin:gridDataCol name="akc264" /> 
		   	<odin:gridDataCol name="elc007" /> 
		   	<odin:gridDataCol name="akb067" /> 
		  	<odin:gridDataCol name="aac004" /> 
		  	<odin:gridDataCol name="nianling" /> 
		  	<odin:gridDataCol name="akc021" />
		  	<odin:gridDataCol name="akb020"/>
		   	<odin:gridDataCol name="aae044"/>
		  	<odin:gridDataCol name="akc190" />
		  	<odin:gridDataCol name="ake023" />
		  	<odin:gridDataCol name="ake024" />
		  	<odin:gridDataCol name="ekc005" />
		  	<odin:gridDataCol name="eke130"/>
		   	<odin:gridDataCol name="eke131"/>
		  	<odin:gridDataCol name="ake020" />
		  	<odin:gridDataCol name="ekz024" />
		    <odin:gridDataCol name="sbzf"/>
		   	<odin:gridDataCol name="ake029"/>
			<odin:gridDataCol name="akc194"/>
			<odin:gridDataCol name="costlist"  />
			<odin:gridDataCol name="aab004" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />	
			<odin:gridColumn  header="就诊结算日期"  dataIndex="ake010" hidden="true"/>
		  	<odin:gridColumn  header="就诊事件ID"   dataIndex="aaz217" hidden="true"/>
		  	<odin:gridColumn  header="结算事件ID"   dataIndex="aaz216"   hidden="true" />
		  	<odin:gridColumn  header="结算次序号"   dataIndex="aae283"  hidden="true"  />
		 	<odin:gridColumn  header=" " dataIndex="aka077"  codeType="aka077" editor="select" edited="false" width="20"/>
		   	<odin:gridColumn  header="结算单" width="50" dataIndex="costlist" renderer="costList" /> 
		   	<odin:gridColumn  header="" dataIndex="eaz025s" width="30"/>
		  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
		  	<odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001" edited="true" editor="text" width="80"/>
		  	<odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false"  width="40"/>
		  	<odin:gridColumn  header="年龄" dataIndex="nianling" width="40"/>
		 	<odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="110"/> 
		    <odin:gridColumn  header="结算时间" dataIndex="akc194" width="112"  />
		   	<odin:gridColumn  header="开始时间" dataIndex="eke130" width="75"/>
		    <odin:gridColumn  header="结束时间" dataIndex="eke131" width="75"/>
		    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
		    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
		    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
		    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="70"/>
		   	<odin:gridColumn  header="险种类型" dataIndex="eae020" codeType="eae020" editor="select" width="60"/>
		   	<odin:gridColumn  header="待遇类别" dataIndex="akc021" codeType="akc021" editor="select" edited="false" width="100"/>
		   	<odin:gridColumn  header="工作单位" dataIndex="aab004" width="130" />  
		   	<odin:gridColumn  header="报销类型" dataIndex="aka130" codeType="aka130" editor="select" width="60"/>
		  	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120"/>
		   	<odin:gridColumn  header="就诊科室" dataIndex="ake023" width="80"/>
		  	<odin:gridColumn  header="病案号" dataIndex="ekz024" width="80"/>
		  	<odin:gridColumn  header="床位号" dataIndex="ake020" width="80"  />  
		  	<odin:gridColumn  header="住院号" dataIndex="akc190" width="60"/>
		   	<odin:gridColumn  header="合计报销金额" dataIndex="elc007" hidden="true" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		        {data:[]}
		</odin:gridJsonData>		
	</odin:editgrid>
	
	<odin:toolBar property="myToolBar">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="所有明细" isLast="true" handler="click" tooltip="所有明细"></odin:buttonForToolBar>
	</odin:toolBar>
	<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
	<odin:editgrid property="grid2" topBarId="myToolBar" bbarId="pagetoolbar" title="收费类别汇总信息"   
				width="768" height="210" rowDbClick="doDbClick1" autoFill="false" pageSize="100" 
				isFirstLoadData="true" forceNoScroll="false" url="/common/pageQueryAction.do?method=query" >
		<odin:gridJsonDataModel>
		   	<odin:gridDataCol name="aka063"/>
		   	<odin:gridDataCol name="eke050"/>
		   	<odin:gridDataCol name="eke051"/>
		   	<odin:gridDataCol name="eke052"/>
		   	<odin:gridDataCol name="eke022"/>
		   	<odin:gridDataCol name="eke053"/>
		   	<odin:gridDataCol name="aaz216"/>
		   	<odin:gridDataCol name="aae283"/>
		   	<odin:gridDataCol name="aaz217"  isLast="true" /> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		   	<odin:gridColumn  header="费用类别" dataIndex="aka063"  codeType="aka063" editor="select"  edited="false"  width="100"/>
		   	<odin:gridColumn  header="总费用" dataIndex="eke053"    width="100"/>
		   	<odin:gridColumn  header="甲类费用" dataIndex="eke050"  width="100"/>
		   	<odin:gridColumn  header=" 自负" dataIndex="eke051"  hidden="true"  width="100"/>
		   	<odin:gridColumn  header="乙类自负" dataIndex="eke022"  edited="true"  width="100"/>
			<odin:gridColumn  header="自费费用" dataIndex="eke052"  width="100"/>
		   	<odin:gridColumn  header="结算id" dataIndex="aaz216" hidden="true"  width="100"/>
		   	<odin:gridColumn  header="次序号" dataIndex="aae283" hidden="true"  width="100"/>
		   	<odin:gridColumn  header="医疗机构id" dataIndex="aaz217"  hidden="true"  isLast="true" width="150"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		        {
			        data:[]
			    }
		</odin:gridJsonData>		
	</odin:editgrid>
<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
		document.all.aae030.value=date.format('Y')+'0101';
		document.all.aae031.value=date.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

