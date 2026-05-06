<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保报销初审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 

<odin:hidden property="eae020"/>
<odin:hidden property="aaz216"/>
<odin:hidden property="aaz218"/>
<odin:hidden property="aaz217"/>
<odin:hidden property="flag"/>

<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" /> 
			 <odin:textEdit property="aae135" label="身份证" />
			 <odin:hidden property="akc021"/>
			 
			 <odin:hidden property="biaoji"/>
		   </tr> 
		   <tr>	
		    <odin:select property="aka130" codeType="aka130" label="报销类型" filter=" aaa105='25' and aaa102<>'53' " width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="aae036bg" label="受理时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae036ed" size="9" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		    <odin:select property="aae016" label="调查状态" data="['0','调查中'],['1','调查结束']"  width="145"/>
			<td colspan="1">
			</td>	     		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>	
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
            
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab004" codeType="EAB004"></odin:gridSelectColJs>	
<odin:editgrid property="grid1" width="768" height="360" autoFill="false" bbarId="pagetoolbar" 
	url="/common/pageQueryAction.do?method=query" pageSize="200" title="报销初审信息" rowDbClick="doDbClick" >
  <odin:gridJsonDataModel>
  	<odin:gridDataCol name="check"/>
  	<odin:gridDataCol name="aac001" />
  	<odin:gridDataCol name="eac001" />
  	<odin:gridDataCol name="eab004" />  
  	<odin:gridDataCol name="aac003" />  
  	<odin:gridDataCol name="aka130" />  
  	<odin:gridDataCol name="ekc001" /> 
  	<odin:gridDataCol name="aae036" />
   	<odin:gridDataCol name="aaz217" />
   	<odin:gridDataCol name="aaz218" />
   	<odin:gridDataCol name="aaz216" />
   	<odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="ekc005" />
  	<odin:gridDataCol name="eae020" />
  	<odin:gridDataCol name="akc021" />
  	<odin:gridDataCol name="eke060" />
  	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
   	<odin:gridDataCol name="aab004" />
  	<odin:gridDataCol name="akc253" />
   	<odin:gridDataCol name="akb081" />
  	<odin:gridDataCol name="akc264" />
	<odin:gridDataCol name="sbzj" />
	<odin:gridDataCol name="eaz003" />
	<odin:gridDataCol name="aae014" />
	<odin:gridDataCol name="ake029" />
	<odin:gridDataCol name="eke133" />
	<odin:gridDataCol name="akb067" />
	<odin:gridDataCol name="eke048" />
	<odin:gridDataCol name="eke045" />
	<odin:gridDataCol name="eke046" />
  <odin:gridDataCol name="elc007" type="float" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn header="选择" width="50"   header="selectall"  gridName="grid1"  dataIndex="check"  editor="checkbox" edited="true"/>
  	<odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" width="60"/>
  	<odin:gridColumn  header="调查结果" dataIndex="eab004" editor="select" width="80"/>
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  	<odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
  	<odin:gridColumn  header="业务类型" dataIndex="aka130" editor="select" edited="false" width="80"/>
  	<odin:gridColumn  header="受理单号"  dataIndex="ekc001" width="80"/>
  	<odin:gridColumn  header="受理时间"  dataIndex="aae036" width="80"/>
   	<odin:gridColumn  header="就诊流水号" hidden="true" dataIndex="aaz217" width="80"/>
   	<odin:gridColumn  header="就诊ID" hidden="true" dataIndex="aaz218" width="80"/>
   	<odin:gridColumn  header="结算流水号" hidden="true" dataIndex="aaz216" width="80"/>
 	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120"/>
  	<odin:gridColumn  header="疾病名称" dataIndex="ekc005" width="80"/>
  	<odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" edited="false" width="70"/>
	<odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" edited="false" width="100"/>
	<odin:gridColumn  header="单位" dataIndex="aab004" edited="false" width="170"/>
  	<odin:gridColumn  header="就诊开始时间" dataIndex="aae030" width="80"/>
  	<odin:gridColumn  header="就诊结束时间" dataIndex="aae031" width="80"/>
  	<odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
  	<odin:gridColumn  header="乙类自负" dataIndex="eke060" width="80"/>
  	<odin:gridColumn  header="自费费用" dataIndex="akc253" width="80"/>
  	<odin:gridColumn  header="可报费用" dataIndex="akb081" width="80"/>
   	<odin:gridColumn  header="现金支付" dataIndex="akb067"  width="80" />
   	<odin:gridColumn  header="社保支付" dataIndex="sbzj"    width="80" />
   	<odin:gridColumn  header="补充支付" dataIndex="ake029"  width="80" />
   	<odin:gridColumn  header="大病支付" dataIndex="eke133"  width="80" />
   	<odin:gridColumn  header="残疾人救助" dataIndex="eke048"  width="80" />
   	<odin:gridColumn  header="民政救助" dataIndex="eke045"  width="80" />
   	<odin:gridColumn  header="民政优抚" dataIndex="eke046"  width="80" />
   	<odin:gridColumn  header="结算次序号" dataIndex="aae283" width="80"/>
	<odin:gridColumn  header="报销金额" dataIndex="elc007"  hidden="true"  width="80" isLast="true"  width="80" />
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
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);	
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
		 document.all.aae036bg.value=sysdate;
		 document.all.aae036ed.value=sysdate;
	});
</script>
<script>
	function query(){
		Ext.getCmp("grid1").store.removeAll();
		var querySQL="select b.aac001,a.eab004,b.aac003,b.eac001,d.aka130,e.ekc001,to_char(e.aae036,'yyyymmdd') aae036,"+
				" c.aaz217,c.aaz218,c.aae044,c.ekc005,d.eae020,d.akc021,d.aaz216,d.aae283," +
				" (select aab004 from ae10 where aaz001=d.aaz001) aab004,"+
				" to_char(c.eke130,'yyyymmdd') aae030,to_char(c.eke131,'yyyymmdd') aae031,"+
				" d.akc264,d.eke060,d.akc253,d.akb081,d.akb067,nvl(d.elc007,0)-(nvl(d.ake029,0)+nvl(d.eke133,0)) sbjf,d.ake029,"+
				" decode(d.eke020,'25',nvl(d.ake029,0)+nvl(d.eke133,0),nvl(d.eke133,0)) eke133,d.eke048,d.eke045,d.eke046,d.elc007" +
				" from kcz6 a,ac01 b,kci2 c,kci5 d,kc01 e " +
				" where a.aac001(+)=c.aac001 and a.ekc001(+)=c.ekc001 and b.aac001=c.aac001 and d.aaz217=c.aaz217 and e.ekc001=c.ekc001";
		if(document.all.eac001.value){
			querySQL=querySQL+" and b.eac001 = '"+document.all.eac001.value+"'";
		} 
		if(document.all.aac003.value){
			querySQL=querySQL+" and b.aac003 = '"+document.all.aac003.value+"'";
		} 
		if(document.all.aae135.value){
			querySQL=querySQL+" and b.aae135 = '"+document.all.aae135.value+"'";
		} 
		if(document.all.aka130.value){
			querySQL=querySQL+" and d.aka130 = '"+document.all.aka130.value+"'";
		}
		if(document.all.aae036bg.value.toString().replace(/(-)/g,"").length>0){
			querySQL=querySQL+" and to_char(e.aae036,'yyyymmdd') >= " + document.all.aae036bg.value.toString().replace(/(-)/g,"");
		}
		if(document.all.aae036ed.value.toString().replace(/(-)/g,"").length>0){
			querySQL=querySQL+" and to_char(e.aae036,'yyyymmdd') <= " + document.all.aae036ed.value.toString().replace(/(-)/g,"");
		}
		if(document.all.aae016.value){
			querySQL=querySQL+" and a.aae016 = '"+document.all.aae016.value+"'";
		}
		querySQL=querySQL+" and d.aae140 = '"+MDParam.param1+"'";
		querySQL=querySQL+" order by d.aaz308";
		odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	}
	function doDbClick(grid, rowIndex, colIndex, event){
		var aac001=grid.store.getAt(rowIndex).get('aac001');
		var eae020=grid.store.getAt(rowIndex).get('eae020');
		var aaz218=grid.store.getAt(rowIndex).get('aaz218');
		var aaz217=grid.store.getAt(rowIndex).get('aaz217');
		var aae283=grid.store.getAt(rowIndex).get('aae283');
		if(aae283=="2"){
			odin.alert("请双击结算次序号为1的那笔记录");
			return;
		}
		var tabs=top.main.tabs;
	    var aid="7ac4f153aa1f8e907583380b0c84a73a";
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}
	  	if(MDParam.param1=='25'){
		  	var tabs=top.main.tabs;
		    var aid="7ac4f153aa1f8e907583380b0c84a73a";
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}
		    odin.loadPageInTab("7ac4f153aa1f8e907583380b0c84a73a","/pages/medicalmgmt/reimburseexpense/OpenReimburseExpenseJbAction.do?aac001="+aac001+"&&eae020="+eae020+"&&aaz218="+aaz218+"&&aaz217="+aaz217,false,"");
	  	} else {
	  		var tabs=top.main.tabs;
		    var aid="D6A64A37E57F5A53D0C3F1EECD3E9561";
		  	var tab=tabs.getItem(aid);
		  	if (tab){tabs.remove(tab);}
	  		odin.loadPageInTab("D6A64A37E57F5A53D0C3F1EECD3E9561","/pages/medicalmgmt/reimburseexpense/OpenReimburseExpenseZbAction.do?aac001="+aac001+"&&eae020="+eae020+"&&aaz218="+aaz218+"&&aaz217="+aaz217,false,"");
	  	}
	}
	function startDate(obj){
		var start1=document.all.aae036bg.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036bg.value="";
       	}
		var start=document.all.aae036bg.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.aae036bg.value=sysdate;
			}
		var startDate=document.all.aae036bg.value; 		
	}
	function endDate(obj){
		var start1=document.all.aae036ed.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae036ed.value="";
       	}
		var startTime=document.all.aae036bg.value;
		var end=document.all.aae036ed.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.aae036ed.value=systime;
			}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.aae036ed.value="";
			}
		var endDate=document.all.aae036ed.value;
	}
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>

