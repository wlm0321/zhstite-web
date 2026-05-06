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
<title>门诊费用审核</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="outpacientVerify.js"></script>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>
		    <tags:BasicPeopleInfoSimple inputWidth="160"/>
		    <td colspan="2">  
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" onkeydown="doTab(this)" onblur="doTime(this)" label="结算日期" required="true" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake010ed" onkeydown="doTab(this)" onblur="doAae031(this)" required="true" size="10"/>
		           </tr>			
		        </table>		        
		     </td> 
		     <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" required="true"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
		</tr>
		<tr>     
		     <odin:select property="aka130" label="报销类型" data="['11','挂号'],['12','普通门诊'],['16','门诊基本特殊病'],['17','门诊补助特殊病']" size="24" />       
		   
		 	 <odin:select property="akc021" label="待遇类别" data="['1','离休'],['2','非离休']" size="20"/>  
		 	 <td colspan="2"></td>
             <td colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td> 
        </tr>	
        <odin:hidden property="aaz107"/>
  		<odin:hidden property="akb020"/> 
  		<odin:hidden property="aac003" />
        <odin:hidden property="aae135" />
		<odin:hidden property="aaz216" />
		<odin:hidden property="ake010" />
	</table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>

<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="gridKc24" autoFill="false" title="门诊就诊信息" pageSize="20" 
      url="/common/pageQueryAction.do?method=query" width="768" height="250" isFirstLoadData="true" rowDbClick="doDbClick">
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz216"/>
  <odin:gridDataCol name="aaz107"/>
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="akc021" />   
  <odin:gridDataCol name="aae044"/>
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="ake010"/>
  <odin:gridDataCol name="ekc005"/>
  <odin:gridDataCol name="akb081" />
  <odin:gridDataCol name="eke060" type="float"/>
  <odin:gridDataCol name="ake051" type="float"/>
  <odin:gridDataCol name="elc007" type="float"/>

  <odin:gridDataCol name="akb067" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
  <odin:gridColumn  header="eae020" dataIndex="eae020" hidden="true"/>
  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="60"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="医疗人员类型" codeType="akc021" editor="select" edited="false" dataIndex="akc021" width="80"/>
  <odin:gridColumn  header=" 定点机构名称  "  dataIndex="aae044" width="100"/>
  <odin:gridColumn  header="就诊号" dataIndex="aaz217" width="80"/>
  <odin:gridColumn  header="就诊结算时间"  dataIndex="ake010" width="80"/>
  <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="80"/>
  <odin:gridColumn  header="总费用"  dataIndex="akb081" width="80"/>
  <odin:gridColumn  header="乙类自负"  dataIndex="eke060" width="80"/>
  <odin:gridColumn  header="自费费用" dataIndex="ake051" width="80"/>
  <odin:gridColumn  header="实际报销费用"  dataIndex="elc007" width="80"/>

  <odin:gridColumn  header="现金支付"  dataIndex="akb067" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<td nowrap="nowrap">
	<input TYPE=checkbox  ID=chk1 onclick="choosebox1()"><font size="2">限制类项目筛选</font>
</td>


<odin:tab id="tab" width="98%" height='250'>
   <odin:tabModel>
       <odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
       <odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>   
</odin:tab>
 
 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/outpacientverify/SaveAction.do?method=save" method="post">
 	<odin:hidden property="eae020" />
 		<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aka075" codeType="aka075"></odin:gridSelectColJs>
		<odin:editgrid property="grid2" autoFill="false" width="768" height="240" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />  
		  <odin:gridDataCol name="aka061" />  
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		 <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  <odin:gridColumn  header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="化学名" dataIndex="aka061" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="text" edited="true" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="aka075" hidden="true" codeType="aka075" editor="select" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		         {data:[]
			    }
		</odin:griddata>		
		</odin:editgrid>

		<odin:editgrid property="grid3"  width="768" height="240" applyTo="gridDiv_grid2">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="aka061" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		 <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  <odin:gridColumn  header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="化学名" dataIndex="aka061" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="text" edited="true" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="aka075" hidden="true" codeType="aka075" editor="select" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		       {data:[]
			    }
		</odin:griddata>		
	</odin:editgrid>
	</odin:form>

</odin:base>
</body>
</html>

