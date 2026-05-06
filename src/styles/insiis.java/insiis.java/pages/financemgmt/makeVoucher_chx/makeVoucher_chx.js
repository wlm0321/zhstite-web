

function save(){
		var gridStore=Ext.getCmp("grid").store;
     	var count = 0;
		var money = 0.0;
		for(var i = 0; i < gridStore.getCount(); i++){
			if(gridStore.getAt(i).get('check') == true){
				money = money + gridStore.getAt(i).get('ead041')
				count = count + 1;
			}
		}
		document.all.count.value = Math.round(count*100)/100;
		document.all.money.value = Math.round(money*100)/100;
		var info = "条数：" + count + "笔，金额：" + Math.round(money*100)/100 + "。是否确认保存？";
		if(count > 0){
			odin.confirm(info,function(btn){     
				if(btn=='ok') {
					odin.getGridJsonData("grid");
     				odin.submit(document.MakeVoucherForm,saveSuccess,null);
				}else{
					return false;
				}    
			},'提示');
			
		}
  		
}

function onQuery(){
	var dto={};
	dto.transdate_beg=document.all.transdate_beg.value;
	dto.transdate_end=document.all.transdate_end.value;
	dto.transno=document.all.transno.value;
	query(dto,querySuccess,null);
}

function querySuccess(response){ 
		var gridStore=Ext.getCmp("grid").store;
  		var gridData=new Array(response.data.length);
  		var i=0;var money=0;
  		for(i=0;i<response.data.length;i++){
  			gridData[i]=new Ext.data.Record({});
  			gridData[i].data.check=false;
  			gridData[i].data.ezd001 =response.data[i].ezd001;
  			gridData[i].data.ead028 =response.data[i].ead028;
			gridData[i].data.ead030 =response.data[i].ead030 ;
			gridData[i].data.aaa121 =response.data[i].aaa121 ;
			gridData[i].data.ead130 =response.data[i].ead130 ;
			gridData[i].data.ead040 =response.data[i].ead040 ;
			gridData[i].data.ead041 =response.data[i].ead041 ;
			gridData[i].data.ead014 =response.data[i].ead014 ;
			gridData[i].data.aae008 =response.data[i].aae008 ;
			gridData[i].data.aae010 =response.data[i].aae010 ;
			gridData[i].data.aae009 =response.data[i].aae009 ;
			gridData[i].data.eaz050 =response.data[i].eaz050 ; 
			gridData[i].data.ead131 =response.data[i].ead131 ;
			gridData[i].data.ead005 =response.data[i].ead005 ;
			gridData[i].data.aaz001 =response.data[i].aaz001 ;
			gridData[i].data.aac001 =response.data[i].aac001 ;
			gridData[i].data.aae011 =response.data[i].aae011 ;
			gridData[i].data.aae036 =response.data[i].aae036 ;
			gridData[i].data.aaz308 =response.data[i].aaz308 ;
			gridData[i].data.aae013 =response.data[i].aae013 ;
			gridData[i].data.eaz052s=response.data[i].eaz052s;
			gridData[i].data.ezd405 =response.data[i].ezd405 ;
			money=money+response.data[i].ead041;
  			}	  
  			document.all.count.value=i;
  			document.all.money.value=money;
  			gridStore.removeAll();
			gridStore.add(gridData);
}
function saveSuccess(){
	alert("保存成功");
}


