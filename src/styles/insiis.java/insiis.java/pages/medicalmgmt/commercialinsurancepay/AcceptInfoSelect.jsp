<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>受理记录</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aaa170" codeType="AAA170" />
<odin:gridSelectColJs name="aae128" codeType="AAE128" />
<odin:gridSelectColJs name="aae129" codeType="AAE129" />
<odin:gridSelectColJs name="aae145" codeType="AAE145" />
<odin:grid property="grid1" title="受理记录" width="580" height="300" autoFill="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="ekc001"/>
		<odin:gridDataCol name="aae127" />
		<odin:gridDataCol name="aae030" />
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="aac003"/>
    	<odin:gridDataCol name="aae135"/>
    	<odin:gridDataCol name="aaa170"/>
    	<odin:gridDataCol name="aae128"/>
    	<odin:gridDataCol name="aae129"/>
    	<odin:gridDataCol name="ake007"/>
    	<odin:gridDataCol name="aae019"/>
    	<odin:gridDataCol name="ake024"/>
    	<odin:gridDataCol name="eke100"/>
    	<odin:gridDataCol name="aae145"/>
    	<odin:gridDataCol name="xgxx"/>
    	<odin:gridDataCol name="eke009"/>
    	<odin:gridDataCol name="eke010"/>
    	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn header="受理单号"  width="80" dataIndex="ekc001" edited="false"/>
  	<odin:gridColumn header="经办时间"  width="80" dataIndex="aae127" edited="false"/>
  	<odin:gridColumn header="生效时间"  width="80" dataIndex="aae030" edited="false"/>
  	<odin:gridColumn header="失效时间"  width="80" dataIndex="aae031" edited="false"/>
  	<odin:gridColumn header="购买人"  width="60" dataIndex="aac003" edited="false"/>
  	<odin:gridColumn header="购买人身份证号"  width="140" dataIndex="aae135" edited="false"/>
  	<odin:gridColumn header="购买人与支出人关系"  width="80" dataIndex="aaa170" codeType="AA170" editor="select" edited="false"/>
  	<odin:gridColumn header="保险公司"  width="120" dataIndex="aae128" codeType="AAE128" editor="select" edited="false"/>
  	<odin:gridColumn header="保险产品"  width="120" dataIndex="aae129" codeType="AAE129" editor="select" edited="false"/>
  	<odin:gridColumn header="购买日期"  width="80" dataIndex="ake007" edited="false"/>
  	<odin:gridColumn header="购买金额"  width="60" dataIndex="aae019" edited="false"/>
  	<odin:gridColumn header="保险单号"  width="60" dataIndex="ake024" edited="false"/>
  	<odin:gridColumn header="银行账户ID" dataIndex="eke100" hidden="true"/>
  	<odin:gridColumn  header="支付方式"  dataIndex="aae145" width="80" codeType="AAE145" editor="select" edited="false"/>
  	<odin:gridColumn header="相关信息"  width="100" dataIndex="xgxx" edited="false"/>
  	<odin:gridColumn header="发票号码"  width="100" dataIndex="eke009" edited="false"/>
  	<odin:gridColumn header="发票代码"  width="200" dataIndex="eke010" edited="false"/>
  	<odin:gridColumn header="备注"  width="80" dataIndex="aae013" isLast="true" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:grid>
<br>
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
	window.returnValue=null;
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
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
		var grid1Store=Ext.getCmp("grid1").store;
  		var rs=new Array(gridData.length);
  		for(i=0;i<gridData.length;i++){
            rs[i]=new Ext.data.Record({});
  			rs[i].data.ekc001=(gridData[i]).ekc001;
  			rs[i].data.aae127=(gridData[i]).aae127;
  			rs[i].data.aae030=(gridData[i]).aae030;
  			rs[i].data.aae031=(gridData[i]).aae031;
  			rs[i].data.aac003=(gridData[i]).aac003;
  			rs[i].data.aae135=(gridData[i]).aae135;
  			rs[i].data.aaa170=(gridData[i]).aaa170;
  			rs[i].data.aae128=(gridData[i]).aae128;
  			rs[i].data.aae129=(gridData[i]).aae129;
  			rs[i].data.ake007=(gridData[i]).ake007;
  			rs[i].data.aae019=(gridData[i]).aae019;
  			rs[i].data.ake024=(gridData[i]).ake024;
  			rs[i].data.aae145=(gridData[i]).aae145;
  			rs[i].data.eke100=(gridData[i]).eke100;
  			rs[i].data.xgxx=(gridData[i]).xgxx;
  			rs[i].data.eke009=(gridData[i]).eke009;
  			rs[i].data.eke010=(gridData[i]).eke010;
  			rs[i].data.aae013=(gridData[i]).aae013;	
        }
		grid1Store.removeAll();
  		grid1Store.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

