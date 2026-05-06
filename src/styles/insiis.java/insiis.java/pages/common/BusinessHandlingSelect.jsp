<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务受理信息选择框</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:grid property="kc01grid" autoFill="false" title="业务受理信息列表" rowDbClick="doDbClick" width="768" height="320" >
<odin:gridJsonDataModel>
	<odin:gridDataCol name="ekc001" />
	<odin:gridDataCol name="aac003" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="eac149" />
	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="eae020" />
	<odin:gridDataCol name="aae011" />
	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="akc264" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="aka130" />
  	<odin:gridDataCol name="ake013" />
  	<odin:gridDataCol name="ekz001s" />
  	<odin:gridDataCol name="ekz001" />
	<odin:gridDataCol name="aae036" />
	<odin:gridDataCol name="aae004" />
	<odin:gridDataCol name="aae005" />
	<odin:gridDataCol name="aae006" />
	<odin:gridDataCol name="aae007" />
	<odin:gridDataCol name="ake020" />
	<odin:gridDataCol name="ake021" />
	<odin:gridDataCol name="ake022" />
	<odin:gridDataCol name="ake023" />
	<odin:gridDataCol name="ake024" />
	<odin:gridDataCol name="ake025" />
	<odin:gridDataCol name="ake026" />
	<odin:gridDataCol name="ake027" />
	<odin:gridDataCol name="eke100" />
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="xgxx" />
	<odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
	<odin:gridRowNumColumn />
	<odin:gridColumn header="受理编号" dataIndex="ekc001" width="80" />
	<odin:gridColumn header="受理日期" dataIndex="aae036" width="80" />
	<odin:gridColumn header="生效时间" dataIndex="aae030" width="80" />
	<odin:gridColumn header="失效时间" dataIndex="aae031" width="80" />
	<odin:gridColumn header="就诊医院ID" dataIndex="aaz107" hidden="true" />
	<odin:gridColumn header="总金额" dataIndex="akc264" width="60" edited="false" />
	<odin:gridColumn header="就诊医院" dataIndex="aae044" width="120"/>
	<odin:gridColumn header="报销类型" dataIndex="aka130" width="100" editor="select" edited="false" codeType="AKA130" />
	<odin:gridColumn header="报销原因" dataIndex="ake013" width="100" editor="select" edited="false" hidden="true" codeType="AKE013" />
	<odin:gridColumn header="意外伤害" dataIndex="ekz001s" width="60" edited="false" />
	<odin:gridColumn header="意外伤害" dataIndex="ekz001" width="60" edited="false" hidden="true" />
	<odin:gridColumn header="姓名" dataIndex="aac003" width="60" />
	<odin:gridColumn header="社保编号" dataIndex="eac001" width="80" />
	<odin:gridColumn header="社会保障卡号" dataIndex="eac149" width="80" />
	<odin:gridColumn header="身份证号" dataIndex="aae135" width="120" />
	<odin:gridColumn header="险种" dataIndex="eae020" editor="select" width="60" />
	<odin:gridColumn header="经办人" dataIndex="aae011" width="60" />
	<odin:gridColumn header="申请人" dataIndex="aae004" width="80" />
	<odin:gridColumn header="申请人与参保人关系" dataIndex="aae005" width="80" />
	<odin:gridColumn header="联系电话" dataIndex="aae006" width="80" />
	<odin:gridColumn header="联系信息" dataIndex="aae007" width="80" />
	<odin:gridColumn header="医疗费用申请单据" dataIndex="ake020" width="130" />
	<odin:gridColumn header="费用汇总清单" dataIndex="ake021" width="80" />
	<odin:gridColumn header="病例及出院小结" dataIndex="ake022" width="120" />
	<odin:gridColumn header="医疗检查报告" dataIndex="ake023" width="100" />
	<odin:gridColumn header="其他证明材料" dataIndex="ake024" width="100" />
	<odin:gridColumn header="申请人身份证明" dataIndex="ake025" width="120" />
	<odin:gridColumn header="授权转账卡折复印件" dataIndex="ake026" width="130" />
	<odin:gridColumn header="其他材料" dataIndex="ake027" width="80" />
	<odin:gridColumn header="银行账号ID" dataIndex="eke100" width="80" hidden="true" />
	<odin:gridColumn header="支付方式" dataIndex="aae145" width="80" hidden="true" />
	<odin:gridColumn header="银行账号信息" dataIndex="xgxx" width="200" hidden="true" />
	<odin:gridColumn header="备注" dataIndex="aae013" width="80" isLast="true" />
</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
		        data:[]
		    }
	</odin:gridJsonData>
</odin:grid>

<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
<script>
function doDbClick(){
	var grid=Ext.getCmp('kc01grid');
	var record=grid.getSelectionModel().getSelections()[0];
	if(record){
		window.returnValue=record.data;
	}else{
		window.returnValue=null;
	}
	window.close();
}
function cancel(){
	window.returnValue=null;
	window.close();
}
Ext.onReady(function(){
	var gridData = window.dialogArguments;
	var kc01gridStore=Ext.getCmp("kc01grid").store;
	var rs=new Array(gridData.length);
	for(i=0;i<gridData.length;i++){
		rs[i]=new Ext.data.Record({});
		rs[i].data.ekc001=gridData[i][0].ekc001;
		rs[i].data.aac003=gridData[i][1].aac003;
		rs[i].data.eac001=gridData[i][1].eac001;
		rs[i].data.eac149=gridData[i][1].eac149;
		rs[i].data.aae135=gridData[i][1].aae135;
		rs[i].data.eae020=gridData[i][0].eae020;
		rs[i].data.aae036=odin.Ajax.formatDate(gridData[i][0].aae036);
		rs[i].data.aae011=gridData[i][3].operatorname;
		rs[i].data.aae030=gridData[i][0].aae030;
		rs[i].data.aae031=gridData[i][0].aae031;
		rs[i].data.akc264=gridData[i][0].akc264;
		rs[i].data.ake013=gridData[i][0].ake013;
		rs[i].data.aka130=gridData[i][0].aka130;
		rs[i].data.ekz001=gridData[i][0].ekz001;
		if(gridData[i][0].ekz001=='1'){
			rs[i].data.ekz001s='是';
		}
		else{
			rs[i].data.ekz001s='否';
		}
		rs[i].data.aae044=gridData[i][0].aae044;
		rs[i].data.aaz107=gridData[i][0].aaz107;
		rs[i].data.aae004=gridData[i][0].aae004;
		rs[i].data.aae005=gridData[i][0].aae005;
		rs[i].data.aae006=gridData[i][0].aae006;
		rs[i].data.aae007=gridData[i][0].aae007;
		rs[i].data.ake020=gridData[i][0].ake020;
		rs[i].data.ake021=gridData[i][0].ake021;
		rs[i].data.ake022=gridData[i][0].ake022;
		rs[i].data.ake023=gridData[i][0].ake023;
		rs[i].data.ake024=gridData[i][0].ake024;
		rs[i].data.ake025=gridData[i][0].ake025;
		rs[i].data.ake026=gridData[i][0].ake026;
		rs[i].data.ake027=gridData[i][0].ake027;
		rs[i].data.aae145=gridData[i][0].aae145;
		rs[i].data.eke100=gridData[i][0].eke100;
		if(gridData[i][2]!=null){
			if(gridData[i][2].eaz050=='1'){
				if(gridData[i][4]!=null){
					rs[i].data.xgxx=gridData[i][4].eaz073;
				} else {
					alert("该人员医保绑定银行账户维护有误，请检查！");
					return false;
				}
			}
			else{
				rs[i].data.xgxx=gridData[i][2].eaz049;
			}
			rs[i].data.xgxx=rs[i].data.xgxx+"; "+gridData[i][2].aae009+"; "+gridData[i][2].aae010;
		}
		else{
			rs[i].data.xgxx='';
		}
		rs[i].data.aae013=gridData[i][0].aae013;
     }
	kc01gridStore.removeAll();
 	kc01gridStore.add(rs);
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



