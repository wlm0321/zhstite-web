<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>生育医疗费登帐</title>
<odin:head/>
</head>
<body>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BenefitVerify.js"></script>
<script type="text/javascript" src="querySumStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="批量取消登帐(<U>P</U>)" handler="doUnsave" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar text="批量登帐(<U>P</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar text="取消登帐(<U>U</U>)" handler="unSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />	
	<odin:buttonForToolBar text="登帐(<U>S</U>)"  handler="doVerify" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitqueryverify/SaveAction.do?method=save" method="post">
<table width="98%" >
<tr>
	<td>
	<odin:groupBox title="输入查询条件">
		<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<td colspan="1">
				<table>
				<tr>
					<td nowrap>&nbsp;&nbsp;&nbsp;</td>
					<odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10" />
					<td nowrap>—</td>
					<odin:dateEdit property="ake010ed" onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
				</tr>			
				</table> 
			</td>
			<odin:select property="akb020" label="定点机构" onchange="getInfo" onblur="oncle(this)"
			url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" 
			tpl="odin.showSelCodeFtl" size="24" hideTrigger="true" displayField="value" minChars="2">
			</odin:select>	
			<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			<tags:BasicPeopleInfoSimple/>
		</tr>
		<tr>
			<td colspan="1">
				<table>
				<tr>
					<odin:dateEdit property="eke111bg" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;登帐日期" onkeydown="doTab(this)" onblur="doTime(this)" size="10" />
					<td nowrap>—</td>
					<odin:dateEdit property="eke111ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/> 
				</tr>
				</table>
			</td>
			<odin:select property="ekz025" label="登帐状态" size="21" codeType="EKZ025Y" editor="false" value="0" />     
			<td><font size="2"></font></td>
  			<odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false" size="20"/>
		</tr>	
		<tr>
			<td colspan="1">
				<table>
				<tr>			   
					<odin:dateEdit property="ake056bg" label="月结算经办日期" onkeydown="doTab(this)" onblur="doTime(this)" size="10" />
					<td nowrap>—</td>
					<odin:dateEdit property="ake056ed" onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
				</tr>
				</table>
			</td>
			<odin:select property="aka130" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;就诊方式" data="['51','门诊'],['52','住院'],['0','全部']" size="20" value="0"/>
			<!--<odin:select property="aka078" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;业务类型" codeType="aka078" size="20" value="0"/>
  			<odin:select property="eae020" label="险种类型" data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value="20" editor="false" size="21"/> -->
			<td><font size="2"></font></td>
			<td nowrap="nowrap" align="right">
				<odin:checkbox property="all" label="全部医院"/>
			</td>
		</tr>
		<tr>
			<td colspan="1" >
				<table id="div_table" style="display:block">			   	 	
					<tr>
						
					</tr>
				</table> 
			</td>
			<!--<odin:select property="akb022" codeType="AKB022" label="结算类型" filter="aaa102 in('1','4','5','6')" editor="false" size="21"/>-->
			<td><font size="2"></font></td>
	        <td colspan="1" align="right" ><odin:button text="查询(<U>S</U>)" handler ="onQuery" /></td> 
  		</tr>
		</table>
	</odin:groupBox>
	</td>
</tr>
</table>
<odin:hidden property="aaz107"/>
<odin:hidden property="aae044"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="ekz025_1"/>
<odin:hidden property="aae011"/>
<odin:hidden property="flag"/>
<odin:hidden property="operatedes" title="操作描述" />
<odin:hidden property="grid1Data" />
<odin:hidden property="param1" />

<odin:toolBar property="myToolBar1">
<odin:fill></odin:fill>
<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>

<odin:window id="window" width="750" height="350" title="费用明细" src="/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp"></odin:window>

<odin:gridSelectColJs name="ekz025" codeType="EKZ025Y" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>		
<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>	
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>  
<odin:gridSelectColJs name="eae020" codeType="EAE0201"></odin:gridSelectColJs>

<odin:gridSelectColJs name="amc026" codeType="AMC026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae101" codeType="AAE101" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="结算信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="100" height="300" width="768" rowDbClick="doDbClick1">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	  	<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aae044" />
		<odin:gridDataCol name="ekz025" />
	  	<odin:gridDataCol name="eac001" />
	  	<odin:gridDataCol name="aac003" /> 
		<odin:gridDataCol name="aka030" />
		<odin:gridDataCol name="aka130" />
		<odin:gridDataCol name="aaz216" /> 
	    <odin:gridDataCol name="aae013" />
	    <odin:gridDataCol name="eke111" />
	    <odin:gridDataCol name="ake056" />
	    <odin:gridDataCol name="ake010" />
		<odin:gridDataCol name="aae030" /> 
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="ekc005" />
		<odin:gridDataCol name="akc264" type="float" /> 
		<odin:gridDataCol name="eke060" />
		<odin:gridDataCol name="akc253" />
		<odin:gridDataCol name="elc007" />
		<odin:gridDataCol name="ekb065" />
		<odin:gridDataCol name="ekb066" />
		<odin:gridDataCol name="akb067" /> 
		<odin:gridDataCol name="ake038" />
		<odin:gridDataCol name="ake039" />
		<odin:gridDataCol name="ake029" /> 
		<odin:gridDataCol name="ake034" />
		<odin:gridDataCol name="ake035" />
		<odin:gridDataCol name="ake036" />
		<odin:gridDataCol name="ake046" />
		<odin:gridDataCol name="ake026" />
		<odin:gridDataCol name="eke024" />
		<odin:gridDataCol name="ake043" />
		<odin:gridDataCol name="ake032" />
		<odin:gridDataCol name="eae020" />
		<odin:gridDataCol name="aae283" />
		<odin:gridDataCol name="aka077"/>
		<odin:gridDataCol name="ekc004"  />
		<odin:gridDataCol name="sbzf"  />
		
		<odin:gridDataCol name="ame001"/>
		<odin:gridDataCol name="ekc005"/>
		<odin:gridDataCol name="amc020"/>
		<odin:gridDataCol name="amc028"/>
		<odin:gridDataCol name="amc026"/>
		<odin:gridDataCol name="aae101"/>
		
		<odin:gridDataCol name="eke048"  />
		<odin:gridDataCol name="eke046"  />
		<odin:gridDataCol name="eke045"  />
		<odin:gridDataCol name="eke133"  />
		<odin:gridDataCol name="bcdbzf"  />
		<odin:gridDataCol name="akc021"  />
		
	   	<odin:gridDataCol name="costlist" isLast="true"/>
   </odin:gridJsonDataModel>
   <odin:gridColumnModel>
   <odin:gridRowNumColumn />	
		<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" width="25" edited="true" />
		<odin:gridColumn  header="结算状态" width="60" dataIndex="ekz025" codeType="EKZ025" edited="false" editor="select" />
		<odin:gridColumn  header="退费标志" width="60" dataIndex="aka077" codeType="AKA077" editor="select" edited="false" />
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60" />
		<odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001" width="80" />
		
		<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAZ0201" editor="select"/>
		<odin:gridColumn  header="待遇类别" dataIndex="akc021" width="60" codeType="AKC021" edited="false" editor="select"/>
		
		<odin:gridColumn  header="就诊医院" width="100" dataIndex="aae044" />
		<odin:gridColumn  header="结算类型" width="80" dataIndex="aka030" editor="select"  codeType="AKA030" edited="false" />
		<odin:gridColumn  header="临床诊断" width="90" dataIndex="ekc005" hidden="true" />
		<odin:gridColumn  header="经办人" width="60" dataIndex="aae013" />
		<odin:gridColumn  header="登帐时间" width="80" dataIndex="eke111" renderer="costList" />
		<odin:gridColumn  header="月结算经办时间" width="80" dataIndex="ake056" />
		<odin:gridColumn  header="结算时间" width="80" dataIndex="ake010" />
		<odin:gridColumn  header="开始时间" width="80" dataIndex="aae030" />
		<odin:gridColumn  header="结束时间" width="80" dataIndex="aae031" />
		<odin:gridColumn  header="报销类型" width="80" dataIndex="aka130" codeType="AKA130" editor="select" edited="false" />
		<odin:gridColumn  header="总费用" width="80" dataIndex="akc264"  edited="false" />
		<odin:gridColumn  header="乙类自负" width="80" dataIndex="eke060" />
		<odin:gridColumn  header="自费费用" width="80" dataIndex="akc253" />
		<odin:gridColumn  header="当年账户" width="80" dataIndex="ake034" hidden="true" />
		<odin:gridColumn  header="历年账户" width="80" dataIndex="ake036" hidden="true" />
		<odin:gridColumn  header="共济账户" width="80" dataIndex="ake046" hidden="true" />
		<odin:gridColumn  header="统筹基金" width="80" dataIndex="ake039" hidden="true" />
		<odin:gridColumn  header="公务员补助" width="90" dataIndex="ake035" hidden="true" />
		<odin:gridColumn  header="单位补助" width="80" editor="number" edited="false"  dataIndex="ake026" hidden="true" /> 
		<odin:gridColumn  header="二乙基金" width="80" edited="false" dataIndex="ake032" hidden="true"/>
		<odin:gridColumn  header="劳模补助" width="80" dataIndex="eke024" hidden="true" />
		<odin:gridColumn  header="离休基金" width="80" dataIndex="ake043" hidden="true" />
		
		<odin:gridColumn  header="残保基金" width="80" dataIndex="eke048" hidden="true" />
		<odin:gridColumn  header="优抚基金" width="80" dataIndex="eke046" hidden="true" />
		<odin:gridColumn  header="民政救助" width="80" dataIndex="eke045" hidden="true" />
<!--		注：ake029 当险种是职工医保或者老办法时 ake029叫做补充保险 当险种是居民医保时 ake029叫做大病保险-->
<!-- 2015年后注： 当险种是职工医保或者老办法时 ake029为补充保险 eke133为大病保险 -->
<!--             当险种是居民医保时          ake029+eke133为大病保险-->

		<odin:gridColumn  header="补充保险" width="80" dataIndex="ake029" hidden="true" />
		<odin:gridColumn  header="大病保险" width="80" dataIndex="eke133" hidden="true" />
		
		<odin:gridColumn  header="生育基金" width="80" dataIndex="ame001" />
		<odin:gridColumn  header="临床诊断" width="80" dataIndex="ekc005" />
		<odin:gridColumn  header="生育发生日期" width="80" dataIndex="amc020" />
		<odin:gridColumn  header="胎儿数" width="80" dataIndex="amc028" />
		<odin:gridColumn  header="生育津贴类型" width="160" dataIndex="amc026" codeType="AMC026" editor="select" edited="false"/>
		<odin:gridColumn  header="是否符合计生政策" width="100" dataIndex="aae101" codeType="AAE101" editor="select" edited="false" />   
		
		<odin:gridColumn  header="合计报销金额" width="100" hidden="true" dataIndex="elc007" />
		<odin:gridColumn  header="自费现金" width="80" dataIndex="ekb066"  />
		<odin:gridColumn  header="自负现金" width="80" dataIndex="ekb065" />
		<odin:gridColumn  header="现金支付" width="110" dataIndex="akb067" />
		<odin:gridColumn  header="社保支付" width="70" dataIndex="sbzf" hidden="true" />
		
		<odin:gridColumn  header="补充大病" width="70" dataIndex="bcdbzf" hidden="true" />
		
		<odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216"  />   
		<odin:gridColumn  header="结算次序号" width="80" dataIndex="aae283" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{'totalCount':0,'data':[]}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:form>

<odin:groupBox title="汇总信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	    	<odin:textEdit property="akc264" label="总费用" disabled="true" size="12"/>   
         	<odin:textEdit property="ake034" label="当年账户" disabled="true" size="12"/>  
      		<odin:textEdit property="ake036" label="历年账户" disabled="true" size="12"/>
      		<odin:textEdit property="ake046" label="共济账户" disabled="true" size="12"/>
	   </tr>
	   <tr>
	   		<odin:textEdit property="ake039" label="统筹基金" disabled="true" size="12"/>     
	      	<odin:textEdit property="ake035" label="公务员补助" disabled="true" size="12"/>  
		 	<odin:textEdit property="ake026" label="单位补助" disabled="true" size="12"/>  
	  	 	<odin:textEdit property="ake032" label="二乙基金" disabled="true" size="12"/>  
	   </tr>
	   <tr>
		   	<odin:textEdit property="eke024" label="劳模基金" disabled="true" size="12"/>      
			<odin:textEdit property="ake043" label="离休基金" disabled="true" size="12"/> 
			<odin:textEdit property="eke048" label="残保基金" disabled="true" size="12"/>
			<odin:textEdit property="eke046" label="优抚基金" disabled="true" size="12"/>
		</tr>
	   <tr>  
			<odin:textEdit property="eke045" label="民政救助" disabled="true" size="12"/>
			<odin:textEdit property="ake029" label="补充保险" disabled="true" size="12"/> 
			<odin:textEdit property="eke133" label="大病保险" disabled="true" size="12"/>  
			<odin:textEdit property="ekb065" label="个人自负现金" disabled="true" size="12"/>
	   </tr>
        	<odin:textEdit property="ekb066" label="个人自费现金" disabled="true" size="12"/>
	      	<odin:textEdit property="akb067" label="现金支付" disabled="true" size="12"/>  
	      	<odin:textEdit property="sbje" label="社保支付" disabled="true" size="12"/> 
			<odin:textEdit property="bcdbzf" label="补充大病" disabled="true" size="12"/>
	  <tr>
			<odin:textEdit property="ame001" label="生育基金" disabled="true" size="12"/>
			<odin:textEdit property="elc007" label="报销总额" disabled="true" size="12"/>
	  </tr>
 </table> 
</odin:groupBox>

</odin:base>
<script>
	Ext.onReady(function(){
		document.all.aae011.value=aae011;
		var filter='';
		if(MDParam.param1=='56'){
			filter = "aaa102 in('5','6')";
	   		odin.loadDataForSelectStore('akb022','AKB022',null,filter,true);
			odin.setSelectValue('akb022','5');
			document.all.eae020.value='20';	
			document.all.akb022.value='5';
		} else if(MDParam.param1=='4') {
			filter = "aaa102 in('4')";
	   		odin.loadDataForSelectStore('akb022','AKB022',null,filter,true);
			odin.setSelectValue('akb022','4');
			var selectData = new Array(4);
			selectData[0] = {};
			selectData[1] = {};
			selectData[2] = {};
			selectData[3] = {};
			
			selectData[0].key = '20';
			selectData[0].value = '职工医保';
			selectData[1].key = '27';
			selectData[1].value = '老办法';
			selectData[2].key = '25';
			selectData[2].value = '居民医保';
			selectData[3].key = '100';
			selectData[3].value = '全部';
			
			odin.reSetSelectData('eae020',selectData);
			odin.setSelectValue('eae020','20');
			document.all.akb022.value='4';
		} else {
			filter = "aaa102 in('1')";
	   		odin.loadDataForSelectStore('akb022','AKB022',null,filter,true);
			odin.setSelectValue('akb022','1');
			var selectData = new Array(4);
			selectData[0] = {};
			selectData[1] = {};
			selectData[2] = {};
			selectData[3] = {};
			if(MDParam.param1 == '20'){
				selectData[0].key = '20';
				selectData[0].value = '职工医保';
				selectData[1].key = '27';
				selectData[1].value = '老办法';
				selectData[2].key = '25';
				selectData[2].value = '居民医保';
				selectData[3].key = '100';
				selectData[3].value = '全部';
			}
			if(MDParam.param1 == '27'){
				selectData[0].key = '27';
				selectData[0].value = '老办法';
			}
			odin.reSetSelectData('eae020',selectData);
			odin.setSelectValue('eae020',MDParam.param1);
			document.all.akb022.value='1';
		}
		var date=SysParam.sysdate;
		var d=new Date(date.format('Y'),(date.format('m')-1),1);
		document.all.ake010ed.value=d.format('Y-m-d');
		d.setDate(d.getDate()-1);
		document.all.ake010ed.value=d.format('Y-m-d');
		document.all.ake010bg.value=d. format('Y-m')+"-01";
	});
	function oncle(obj){
		if(obj.value==""){                  
			document.all.aaz107.value="";       
			odin.setSelectValue("aae044","");                                  
	  }                                 
	}                                   
	
</script>
</body>
</html>
<tags:SysParam/>

