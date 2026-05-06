<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	String description = SysUtil.getCacheCurrentUser().getUser().getDescription();
	String operatorname = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
	//System.out.println(userid);
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
var userid="<%=userid%>";
var description="<%=description%>";
var operatorname="<%=operatorname%>";
</script>
<title>民政业务提醒</title>
<odin:head/>
<script type="text/javascript" src="civilreminder.js"></script>
<script type="text/javascript" src="daiyuStub.js"></script>
</head>
<body>
<odin:panel title="业务提醒" property="panel0" contentEl="div0" collapsible="true" collapsed="false" frame="true" />
<div id="div0">
	<label id="warn" style="font-size:18px;color:red;"></label>
</div>
<div id="div_c1" >
	<odin:panel title="低保业务" property="panel1" contentEl="div1" collapsible="true" collapsed="true" frame="true"/>
	<div id="div1"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc184" codeType="HKC184" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid1" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="hkc311"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="functionid"/>
			  <odin:gridDataCol name="opseno"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135"/>
			  <odin:gridDataCol name="hkc310"/>
			  <odin:gridDataCol name="hkc037"/>
			  <odin:gridDataCol name="hkc184"/>
			  <odin:gridDataCol name="hkc052"/> 
			  <odin:gridDataCol name="aae011"/>
			  <odin:gridDataCol name="aae217" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="100" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="流程流水号" width="80" hidden="true" edited="false" dataIndex="hkc311" />
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="functionid" width="80" hidden="true" edited="false" dataIndex="functionid" />
		  	  <odin:gridColumn  header="opseno" width="80" hidden="true" edited="false" dataIndex="opseno" />
		  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="身份证" width="110" edited="false" dataIndex="aae135" />
		  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="HKC310" editor="select" dataIndex="hkc310" />
			  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
			  <odin:gridColumn  header="结果" width="70" edited="false" dataIndex="hkc184" editor="select" codeType="hkc184" />
			  <odin:gridColumn  header="备注"  width="190" dataIndex="hkc052" edited="false"/>
			  <odin:gridColumn  header="经办人"   width="50" dataIndex="aae011" edited="false"  edited="false"/>
			  <odin:gridColumn  header="经办时间" width="80" dataIndex="aae217"  edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>
<div id="div_c2" >
	<odin:panel title="低收入业务" property="panel2" contentEl="div2" collapsible="true" collapsed="true" frame="true"/>
	<div id="div2"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc184" codeType="HKC184" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid2" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="hkc311"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="functionid"/>
			  <odin:gridDataCol name="opseno"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135"/>
			  <odin:gridDataCol name="hkc310"/>
			  <odin:gridDataCol name="hkc037"/>
			  <odin:gridDataCol name="hkc184"/>
			  <odin:gridDataCol name="hkc052"/> 
			  <odin:gridDataCol name="aae011"/>
			  <odin:gridDataCol name="aae217" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="100" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="流程流水号" width="80" hidden="true" edited="false" dataIndex="hkc311" />
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="functionid" width="80" hidden="true" edited="false" dataIndex="functionid" />
		  	  <odin:gridColumn  header="opseno" width="80" hidden="true" edited="false" dataIndex="opseno" />
		  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="身份证" width="110" edited="false" dataIndex="aae135" />
		  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="HKC310" editor="select" dataIndex="hkc310" />
			  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
			  <odin:gridColumn  header="结果" width="70" edited="false" dataIndex="hkc184" editor="select" codeType="hkc184" />
			  <odin:gridColumn  header="备注"  width="190" dataIndex="hkc052" edited="false"/>
			  <odin:gridColumn  header="经办人"   width="50" dataIndex="aae011" edited="false"  edited="false"/>
			  <odin:gridColumn  header="经办时间" width="80" dataIndex="aae217"  edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>
<div id="div_c3" >
	<odin:panel title="死亡人员" property="panel3" contentEl="div3" collapsible="true" collapsed="false" frame="true"/>
	<div id="div3"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid3" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="aab301"/>
			  <odin:gridDataCol name="eab009"/>
			  <odin:gridDataCol name="eab030"/>
			  <odin:gridDataCol name="hkc070"/>
			  <odin:gridDataCol name="hkc071"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135"/>
			  <odin:gridDataCol name="aae217_d"/> 
			  <odin:gridDataCol name="aae217_s" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="30" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="区" width="70" edited="false" codeType="AAB301" editor="select" dataIndex="aab301" />
		  	  <odin:gridColumn  header="镇、街道" width="60" edited="false" codeType="EAB009" editor="select" dataIndex="eab009" />
		  	  <odin:gridColumn  header="村、社区" width="60" edited="false" codeType="EAB030" editor="select" dataIndex="eab030" />
		  	  <odin:gridColumn  header="户主" width="50" edited="false" dataIndex="hkc070" />
		  	  <odin:gridColumn  header="户主身份证" width="120" edited="false" dataIndex="hkc071" />
		  	  <odin:gridColumn  header="死亡人员" width="60" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="死亡人员身份证" width="120" edited="false" dataIndex="aae135" />
			  <odin:gridColumn  header="死亡时间"  width="70" dataIndex="aae217_d"  edited="false"/>
			  <odin:gridColumn  header="传输时间" width="120" dataIndex="aae217_s"  edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>
<div id="div_c4" >
	<odin:panel title="新增参保人员" property="panel4" contentEl="div4" collapsible="true" collapsed="false" frame="true"/>
	<div id="div4"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid4" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="aab301"/>
			  <odin:gridDataCol name="eab009"/>
			  <odin:gridDataCol name="eab030"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135"/>
			  <odin:gridDataCol name="aae217_d"/> 
			  <odin:gridDataCol name="aae217_s" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="30" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="区" width="70" edited="false" codeType="AAB301" editor="select" dataIndex="aab301" />
		  	  <odin:gridColumn  header="镇、街道" width="60" edited="false" codeType="EAB009" editor="select" dataIndex="eab009" />
		  	  <odin:gridColumn  header="村、社区" width="60" edited="false" codeType="EAB030" editor="select" dataIndex="eab030" />
		  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="身份证" width="120" edited="false" dataIndex="aae135" />
			  <odin:gridColumn  header="参保时间"  width="70" dataIndex="aae217_d"  edited="false"/>
			  <odin:gridColumn  header="传输时间" width="120" dataIndex="aae217_s"  edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>
<div id="div_c5" >
	<odin:panel title="重新经济核对家庭" property="panel5" contentEl="div5" collapsible="true" collapsed="true" frame="true"/>
	<div id="div5"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc012" codeType="HKC012" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid5" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="aab301"/>
			  <odin:gridDataCol name="eab009"/>
			  <odin:gridDataCol name="eab030"/>
			  <odin:gridDataCol name="hkc070"/>
			  <odin:gridDataCol name="hkc071"/>
			  <odin:gridDataCol name="hkc012"/>
			  <odin:gridDataCol name="hkc187"/> 
			  <odin:gridDataCol name="hkc079"/> 
			  <odin:gridDataCol name="btmonths" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="30" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="区" width="70" edited="false" codeType="AAB301" editor="select" dataIndex="aab301" />
		  	  <odin:gridColumn  header="镇、街道" width="60" edited="false" codeType="EAB009" editor="select" dataIndex="eab009" />
		  	  <odin:gridColumn  header="村、社区" width="60" edited="false" codeType="EAB030" editor="select" dataIndex="eab030" />
		  	  <odin:gridColumn  header="户主" width="50" edited="false" dataIndex="hkc070" />
		  	  <odin:gridColumn  header="身份证" width="120" edited="false" dataIndex="hkc071" />
		  	  <odin:gridColumn  header="低保类型" width="70" edited="false" codeType="HKC012" editor="select" dataIndex="hkc012" />
			  <odin:gridColumn  header="审核时间"  width="70" dataIndex="hkc187"  edited="false"/>
			  <odin:gridColumn  header="上次核对时间"  width="70" dataIndex="hkc079"  edited="false"/>
			  <odin:gridColumn  header="间隔月数" width="60" dataIndex="btmonths"  edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>


<div id="div_c6" >
	<odin:panel title="分流信息" property="panel6" contentEl="div6" collapsible="true" collapsed="true" frame="true"/>
	<div id="div6"> 
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid6" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="aab301"/>
			  <odin:gridDataCol name="eab009"/>
			  <odin:gridDataCol name="eab030"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135"isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="50" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="区" width="70" edited="false" codeType="AAB301" editor="select" dataIndex="aab301" />
		  	  <odin:gridColumn  header="镇、街道" width="60" edited="false" codeType="EAB009" editor="select" dataIndex="eab009" />
		  	  <odin:gridColumn  header="村、社区" width="60" edited="false" codeType="EAB030" editor="select" dataIndex="eab030" />
		  	  <odin:gridColumn  header="户主" width="50" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="户主身份证" width="120" edited="false" dataIndex="aae135" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_c7" >
	<odin:panel title="享受待遇人员" property="panel7" contentEl="div7" collapsible="true" collapsed="false" frame="true"/>
	<div id="div7"> 
		<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid7" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false"  >
		<odin:gridJsonDataModel>
			  <odin:gridDataCol name="aaa"/>
			  <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="hkc001"/>
			  <odin:gridDataCol name="aab301"/>
			  <odin:gridDataCol name="eab009"/>
			  <odin:gridDataCol name="eab030"/>
			  <odin:gridDataCol name="eae007"/>
			  <odin:gridDataCol name="aae019"/>
			  <odin:gridDataCol name="aac003"/>
			  <odin:gridDataCol name="aae135" isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="操作"  width="30" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
		  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
		  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
		  	  <odin:gridColumn  header="区" width="70" edited="false" codeType="AAB301" editor="select" dataIndex="aab301" />
		  	  <odin:gridColumn  header="镇、街道" width="60" edited="false" codeType="EAB009" editor="select" dataIndex="eab009" />
		  	  <odin:gridColumn  header="村、社区" width="60" edited="false" codeType="EAB030" editor="select" dataIndex="eab030" />
		  	  <odin:gridColumn  header="待遇开始时间" width="50" edited="false" dataIndex="eae007" />
		  	  <odin:gridColumn  header="享受金额" width="50" edited="false" dataIndex="aae019" />
		  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
		  	  <odin:gridColumn  header="身份证" width="120" edited="false" dataIndex="aae135" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<script>
	Ext.onReady(function(){
		LoadMe();
	});
</script>
</body>
</html>

