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
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
var userid="<%=userid%>";
var description="<%=description%>";
var operatorname="<%=operatorname%>";
</script>
<title>核对申请列表</title>
<odin:head/>
<script type="text/javascript" src="ApplyInfoList.js"></script>
</head>
<body>
<odin:hidden property="aac001"/><!-- 人员ID -->	
<odin:hidden property="hkc001"/><!-- 业务申请号 -->	
<odin:hidden property="hkc142"/><!-- 核对申请类别 -->	
<div id="div_c1" >
	<odin:panel title="核对申请明细" property="panel1" contentEl="div1" collapsible="true" collapsed="false" frame="true"/>
	<div id="div1"> 
		<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eab030" codeType="EAB030"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc009" codeType="HKC009"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc010" codeType="HKC010"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc012" codeType="HKC012"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc013" codeType="HKC013"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc015" codeType="HKC015"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc016" codeType="HKC016"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc017" codeType="HKC017"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc142" codeType="HKC142"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid1" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="446" height="235" autoFill="false" rowDbClick="setValue" >
		<odin:gridJsonDataModel>
			  	<odin:gridDataCol name="aaa"/>
			  	<odin:gridDataCol name="hkc142"/>
			  	<odin:gridDataCol name="hkc070"/>
				<odin:gridDataCol name="hkc071"/>
			  	<odin:gridDataCol name="hkc001"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="hkc002"/>
				<odin:gridDataCol name="hkc003"/>
				<odin:gridDataCol name="hkc004"/>
				<odin:gridDataCol name="hkc005"/>
				<odin:gridDataCol name="hkc006"/>
				<odin:gridDataCol name="hkc007"/>
				<odin:gridDataCol name="hkc008"/>
				<odin:gridDataCol name="aab301"/>
				<odin:gridDataCol name="eab009"/>
				<odin:gridDataCol name="eab030"/>
				<odin:gridDataCol name="hkc009"/>
				<odin:gridDataCol name="hkc010"/>
				<odin:gridDataCol name="hkc011"/>
				<odin:gridDataCol name="hkc012"/>
				<odin:gridDataCol name="hkc013"/>
				<odin:gridDataCol name="hkc014"/>
				<odin:gridDataCol name="hkc015"/>
				<odin:gridDataCol name="hkc016"/>
				<odin:gridDataCol name="hkc017"/>
				<odin:gridDataCol name="hkc018"/>
				<odin:gridDataCol name="hkc019"/>
				<odin:gridDataCol name="hkc020"/>
				<odin:gridDataCol name="hkc021"/>
				<odin:gridDataCol name="hkc022"/>
				<odin:gridDataCol name="aaz002"/>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="hkc055"/>
				<odin:gridDataCol name="hkc056"/>
				<odin:gridDataCol name="hkc057"/>
				<odin:gridDataCol name="hkc058"/>
				<odin:gridDataCol name="hkc059"/>
				<odin:gridDataCol name="hkc060"/>
				<odin:gridDataCol name="hkc061"/>
				<odin:gridDataCol name="hkc062"/>
				<odin:gridDataCol name="hkc063"/>
				<odin:gridDataCol name="hkc064"/>
				<odin:gridDataCol name="hkc065"/>
				<odin:gridDataCol name="hkc066"/>
				<odin:gridDataCol name="hkc067"/>
				<odin:gridDataCol name="aae006"/>
				<odin:gridDataCol name="aae008"/>
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="hkc176"/>
				<odin:gridDataCol name="hkc177"/>
				<odin:gridDataCol name="aae012"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc178"/>
				<odin:gridDataCol name="hkc179"/>
				<odin:gridDataCol name="hkc180"/>
				<odin:gridDataCol name="hkc181"/>
				<odin:gridDataCol name="hkc182"/>
				<odin:gridDataCol name="hkc183"/>
				<odin:gridDataCol name="hkc165"/>
				<odin:gridDataCol name="hkc166"/>
				<odin:gridDataCol name="hkc035"/>
				<odin:gridDataCol name="hkc036"/>
				<odin:gridDataCol name="hkc037"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
		  	  <odin:gridColumn  header="aaa"  width="60" dataIndex="aaa" hidden="true" edited="false" align="center"/>
		  	  <odin:gridColumn header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
		  	  <odin:gridColumn header="户主姓名"       dataIndex="hkc070" hidden="false" edited="false" width="60"/>
			  <odin:gridColumn header="户主身份证"     dataIndex="hkc071" hidden="false" edited="false" width="117"/>
		  	  <odin:gridColumn header="申请业务号"       dataIndex="hkc001" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员内码"       dataIndex="aac001" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="养老金情况"     dataIndex="hkc002" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="领取失业金"     dataIndex="hkc003" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="车辆情况"       dataIndex="hkc004" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="购房情况"       dataIndex="hkc005" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="住房公积金情况"  dataIndex="hkc006" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="工商登记情况"    dataIndex="hkc007" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="银行存款情况"    dataIndex="hkc008" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="所属区"         dataIndex="aab301" hidden="false" edited="false" width="60" codeType="AAB301" editor="select"/>
				<odin:gridColumn header="镇街道"         dataIndex="eab009" hidden="false" edited="false" width="80" codeType="EAB009" editor="select"/>
				<odin:gridColumn header="村社区"         dataIndex="eab030" hidden="false" edited="false" width="80" codeType="EAB030" editor="select"/>
				<odin:gridColumn header="申请类别"        dataIndex="hkc009" hidden="true" edited="false" width="80" codeType="HKC009" editor="select"/>
				<odin:gridColumn header="家庭类别"        dataIndex="hkc010" hidden="true" edited="false" width="80" codeType="HKC010" editor="select"/>
				<odin:gridColumn header="户主内码"        dataIndex="hkc011" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="低保类型"        dataIndex="hkc012" hidden="true" edited="false" width="80" codeType="HKC012" editor="select"/>
				<odin:gridColumn header="家庭户口"        dataIndex="hkc013" hidden="true" edited="false" width="80" codeType="HKC013" editor="select"/>
				<odin:gridColumn header="家庭总人口"      dataIndex="hkc014" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="困难类型"        dataIndex="hkc015" hidden="true" edited="false" width="80" codeType="HKC015" editor="select"/>
				<odin:gridColumn header="住房性质"        dataIndex="hkc016" hidden="true" edited="false" width="80" codeType="HKC016" editor="select"/>
				<odin:gridColumn header="住房结构"        dataIndex="hkc017" hidden="true" edited="false" width="80" codeType="HKC017" editor="select"/>
				<odin:gridColumn header="住房总面积"      dataIndex="hkc018" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人均使用面积"    dataIndex="hkc019" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="帮扶意愿"       dataIndex="hkc020" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="致贫原因"       dataIndex="hkc021" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="家庭备注"       dataIndex="hkc022" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="业务id"        dataIndex="aaz002" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="房产处数"       dataIndex="hkc055" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="总面积"         dataIndex="hkc056" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人均面积"       dataIndex="hkc057" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="房产用途"       dataIndex="hkc058" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="车辆数"         dataIndex="hkc059" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="车辆品牌"       dataIndex="hkc060" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="车辆号码"       dataIndex="hkc061" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="车辆用途"       dataIndex="hkc062" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="存款"          dataIndex="hkc063" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="股票"          dataIndex="hkc064" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="基金"          dataIndex="hkc065" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="债券"          dataIndex="hkc066" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="其他"          dataIndex="hkc067" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="住址"          dataIndex="aae006" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="发放银行"       dataIndex="aae008" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="银行账号"       dataIndex="aae010" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="享受待遇人数"    dataIndex="hkc176" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="享受待遇金额"    dataIndex="hkc177" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="补登录入人员"    dataIndex="aae012" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="补登录入时间"    dataIndex="aae217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="初次享受低保时间" dataIndex="hkc178" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="孤儿人数"        dataIndex="hkc179" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="城镇人数"        dataIndex="hkc180" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="农村人数"        dataIndex="hkc181" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="城镇低保标准"     dataIndex="hkc182" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="农村低保标准"     dataIndex="hkc183" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="电话"           dataIndex="hkc165" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="邮编"           dataIndex="hkc166" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="提交时间"       dataIndex="hkc035" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="提交人"         dataIndex="hkc036" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="提交机构"       dataIndex="hkc037" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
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
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
		LoadMe();
	});
	
	function doExec(){
		var hkc001 = document.all.hkc001.value;
		var hkc142 = document.all.hkc142.value;
		//var benefitListStore=Ext.getCmp("list").store;
		//var listData=new Array();
 		//for(i=0;i<benefitListStore.data.length;i++){  
  		//	listData[i]=new Ext.data.Record({});
	  	//	listData[i].data.lbrackrt=benefitListStore.data.itemAt(i).get('lbrackrt');
	  	//	listData[i].data.field=benefitListStore.data.itemAt(i).get('field');
	  	//	listData[i].data.operator=benefitListStore.data.itemAt(i).get('operator');
	  	//	listData[i].data.value=benefitListStore.data.itemAt(i).get('value');
	  	//	listData[i].data.values=benefitListStore.data.itemAt(i).get('values');
	  	//	listData[i].data.rbracket=benefitListStore.data.itemAt(i).get('rbracket');
	  	//	listData[i].data.logic=benefitListStore.data.itemAt(i).get('logic');	
	  	//	listData[i].data.aaa100=benefitListStore.data.itemAt(i).get('aaa100');	
	  	//	listData[i].data.aaaa=benefitListStore.data.itemAt(i).get('aaaa');		
		//}
		
		var dto = {};
		dto.hkc001 = hkc001;
		dto.hkc142 = hkc142;
		//dto.listData = listData;
		
		//alert(dto.listData);
		
		window.returnValue=dto;
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
</script>
</body>
</html>

