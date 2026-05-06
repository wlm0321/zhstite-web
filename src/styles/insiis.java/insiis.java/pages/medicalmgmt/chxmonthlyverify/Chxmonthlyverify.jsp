<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Chxmonthlyverify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar text="查询" handler ="onQuery" iconCls="iconToolBarBtnQuery" />
	<odin:buttonForToolBar text="生成结算数据(<U>C</U>)" handler="onSave"  iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>



<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>
		<td colspan="3">       
    	<table>
    	<tr>
      		<odin:dateEdit property="aae002_str" label="开始年月" format="Ym" required="true"/>
         	<odin:dateEdit property="aae002_end" label="结束年月" format="Ym"/>		
         	<odin:select property="aaz107" label="机构名称" codeType="AKB020" filter="aaa102 like '330400%'" />
  		</tr>
		</table>
		</td>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/chxmonthlyverify/SaveAction.do?method=Save" method="post">
<odin:hidden property="saveData"/>
<odin:grid property="grid1" autoFill="false" title="机构费用拨付信息" width="780" height="280" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
	<odin:gridDataCol name="id" />
	<odin:gridDataCol name="aka018" />
	<odin:gridDataCol name="aaa027" />
	<odin:gridDataCol name="aae002" />
	<odin:gridDataCol name="akc194" />
  	<odin:gridDataCol name="akb020" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aae008" />
  	<odin:gridDataCol name="aae009" />
  	<odin:gridDataCol name="aae010" />
  	<odin:gridDataCol name="akc264" type="float"/>
  	<odin:gridDataCol name="elc007" type="float"/>
  	<odin:gridDataCol name="aaz272" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
    <odin:gridColumn  header="ID" dataIndex="id" hidden="true" />
    <odin:gridColumn  header="结算状态" dataIndex="aka018" width="60"/>
  	<odin:gridColumn  header="统筹区" dataIndex="aaa027" width="60"/>
  	<odin:gridColumn  header="业务年月" dataIndex="aae002" width="60"/>
  	<odin:gridColumn  header="所属结算日期" dataIndex="akc194" width="120"/>
  	<odin:gridColumn  header="机构编码" dataIndex="akb020" width="160"/>
  	<odin:gridColumn  header="机构名称" dataIndex="aae044" width="160"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" width="160"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="160"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="160"/>
    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
    <odin:gridColumn  header="合计报销" dataIndex="elc007" width="90"/>
    <odin:gridColumn  header="" dataIndex="aaz272" hidden="true" isLast="true"   />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

</odin:form>






</odin:base>
</body>
</html>

