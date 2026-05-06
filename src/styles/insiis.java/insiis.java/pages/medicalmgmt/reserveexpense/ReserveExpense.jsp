<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>预留款比例维护</title>
<odin:head/>
<script type="text/javascript" src="ReserveExpense.js"></script>
<script type="text/javascript" src="reserveQueryStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reserveexpense/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="aaz107"/>
<odin:hidden property="akb020"/>
<odin:hidden property="aae140"/>
<odin:hidden property="aae0010"/>
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
			 <tr> 
				 <odin:textEdit property="aae001" label="医保年度"/>  
		         <td><odin:button text="查询" handler ="getApplyInfo1" /></td>
		         <td width="400"></td>
             </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:gridSelectColJs name="aka101" codeType="AKA101"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:editgrid autoFill="false"  property="grid5" title="预留明细信息" width="768" height="230" rowDbClick="checkItem" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aaz274" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aae001" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aka101" />
	  <odin:gridDataCol name="akb082" />
	  <odin:gridDataCol name="eke074" />
	  <odin:gridDataCol name="eke081" />
	  <odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn/>
	  <odin:gridColumn  header="医疗机构费用结算预留款比例ID" hidden="true" dataIndex="aaz274" width="80" />
	  <odin:gridColumn  header="医疗机构"  dataIndex="aae044" width="100" />
	  <odin:gridColumn  header="医疗机构id" hidden="true" dataIndex="aaz107" width="70"/>
	  <odin:gridColumn  header="险种类型" hidden="true" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" width="70"/>
	  <odin:gridColumn  header="统筹区编码" hidden="true" dataIndex="aaa027" width="70"/>
	  <odin:gridColumn  header="年度"  dataIndex="aae001" width="70"/>
	  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="70"/>
	  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="70"/>
	  <odin:gridColumn  header="医院等级" dataIndex="aka101" hidden="true" codeType="AKA101" editor="select" edited="false" width="70"/>
	  <odin:gridColumn  header="预留比例" dataIndex="akb082" width="60"/>
	  <odin:gridColumn  header="统筹定额标准"  dataIndex="eke074" width="80"/>
	  <odin:gridColumn  header="统筹定额标准2" dataIndex="eke081" width="90"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="100"/>
	</odin:gridColumnModel>	
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>
<odin:groupBox width="98%" title="预留款信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" 
  	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="27" label="医疗机构">		   
	 </odin:select>	
	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
     <odin:dateEdit property="aae030" label="开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="24"/>
     <odin:dateEdit property="aae031" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="24"/>
   </tr>
   <tr>
   	 <odin:textEdit property="akb082" label="预留比例" size="27"/>
   	 <td></td>
   	 <odin:textEdit property="eke074" label="统筹定额标准" size="27"/><odin:hidden property="aaz274"/>
   	 <odin:textEdit property="eke081" label="统筹定额标准2" size="27"/> 
   </tr>   	 
   <tr>
	   <table>
	   <tr>
	     <td width="26"></td>
	   	 <odin:textEdit property="aae013" label="备注"  colspan="3" size="50"/>
	   </tr>
	   </table>
  </tr>
</table>
</odin:groupBox> 
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	    <td width="450"></td>
	    <td>
	    <table>
	    <tr>
	    <td width="40"><odin:textEdit property="aae0011" size="10" label="年度"/></td>
	    <td width="40"><odin:button text="复制至该年度" handler ="addyear" /></td>
	    <td width="40"><odin:button text="保存" handler ="save" /></td>
	    </tr>
	    </table>
	    </td>
   </tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

