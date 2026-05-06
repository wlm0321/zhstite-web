function initPage(){//默认查询时间显示
       var date=new Date();
       var year=date.getYear();
       var month=date.getMonth()+1;
      // var day=date.getDate();
       if(month<10){
          month="0"+month;
       }
       var day="01";
       starttime=year+"-"+month+"-"+day;
       
       var date2 = new Date(year, month, 0); 
       endtime=year+"-"+month+"-"+date2.getDate();
       document.all.start.value=starttime;
       document.all.end.value=endtime;
}

function query(){
    var sd=document.all.start.value;
    var ed = document.all.end.value;
    var ead041=document.all.ead041first.value;
    if(ead041==''){
       ead041=0.0;
    }
    var aac003=document.all.aac003.value;
    var aae135=document.all.aae135.value;
    var ead041new=document.all.ead041new.value;
    var ead138=document.all.ead138old.value;
    if(ead041new==''){
       ead041new=0.0;
    }
	getAd54Info(MDParam.param1,sd,ed,ead041,aac003,aae135,ead041new,ead138,getAd54InfoSucc,null);
}


function getAd54InfoSucc(response){
     var ad54ListStore=Ext.getCmp("ad54List").store;
  	 var ad54ListData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ad54ListData[i]=new Ext.data.Record({});
  			ad54ListData[i].data.aaz308=response.data[i].aaz308;
  			ad54ListData[i].data.aaa121=response.data[i].aaa121;
  			ad54ListData[i].data.ead134=response.data[i].ead134;
  			ad54ListData[i].data.ead041=response.data[i].ead041;
  			ad54ListData[i].data.ead138=response.data[i].ead138;
  			ad54ListData[i].data.ead014=response.data[i].ead014;
  			ad54ListData[i].data.ead131=odin.Ajax.formatDate(response.data[i].ead131);
  		}       			
  		ad54ListStore.removeAll();
  		ad54ListStore.add(ad54ListData);  		
}	
function getAd55Infos(grid,rowIndex){	 
     document.all.aaz308_s.value=grid.store.getAt(rowIndex).get('aaz308');
	 odin.setSelectValue("ead014",grid.store.getAt(rowIndex).get('ead014'));
	 odin.setSelectValue("ead134",grid.store.getAt(rowIndex).get('ead134'));
	 document.all.ead138.value=grid.store.getAt(rowIndex).get('ead138');
	 document.all.ead131.value=grid.store.getAt(rowIndex).get('ead131');
	 document.all.ead041Ad54.value=grid.store.getAt(rowIndex).get('ead041');
	 var aaz308=document.all.aaz308_s.value;
	 getAd55Info(aaz308,getAd55InfoSucc,null);
}
function getAd55InfoSucc(response){
    var ad55ListStore=Ext.getCmp("ad55List").store;
  	var ad55ListData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ad55ListData[i]=new Ext.data.Record({});
  			ad55ListData[i].data.check = true;
  			ad55ListData[i].data.ead137=response.data[i].ead137;
  			ad55ListData[i].data.aaz308=response.data[i].aaz308;
  			ad55ListData[i].data.aac003=response.data[i].aac003;
  			ad55ListData[i].data.aaa157=response.data[i].aaa157;
  			ad55ListData[i].data.ead041=response.data[i].ead041;
  			ad55ListData[i].data.aae135=response.data[i].aae135;
  			ad55ListData[i].data.ead164=response.data[i].ead164;
  		}       			
  		ad55ListStore.removeAll();
  		ad55ListStore.add(ad55ListData);  		
}
/*
控制已有主键列不能编辑
*/
function beforeedit(e){ 
        var grid = e.grid;
        var field = e.field;
        var row = e.row;
        var column = e.column;
        var rowData = grid.store.getAt(row);
        var value=odin.ext.getCmp('ad55List').store.getAt(row). get('ead164');
		var ead134 = document.all.ead134.value;
        if(value==1){
        	 e.cancel=true;
        }else{
			if(ead134!= '' || ead134!=null){
				ead134 = ead134.substring(0,2)+'0009';
				var str = "aaa102 in('"+ead134+"')"
				odin.loadDataForSelectStore('aaa157_filter','AAA157',null,str);
			}	
		}
		
	}
	
	function doSave(){	
    if(Ext.getCmp('ad55List').store.getCount()<=1){
       saveok();
    }
	for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
	  if(Ext.getCmp('ad55List').store.getAt(i).get('aac003')==""){
	  	odin.alert("姓名不能为空");
       	return false; 
	  }else{
	     var name=Ext.getCmp('ad55List').store.getAt(i).get('aac003');
	  }
	  
	  if(Ext.getCmp('ad55List').store.getAt(i).get('ead041')==""){
	  	odin.alert("金额不能为空");
       	return false; 
	  }else{
	     var money=Ext.getCmp('ad55List').store.getAt(i).get('ead041');
	  }
	  for(j=i+1;j<Ext.getCmp('ad55List').store.getCount();j++){
	     if(Ext.getCmp('ad55List').store.getAt(j).get('aac003')==name&&Ext.getCmp('ad55List').store.getAt(j).get('ead041')==money){
	     odin.confirm('你输入的金额出现了重复的多条记录是否继续？',function(btn){     
		 if(btn=='ok'){
			saveok();
		}else{
			return false;
		}    
	        },'提示');
	     }else{
	     saveok();
	     return false;
	     }
	  }
	}
} 
function saveok(){
	var a = 0.0;	
	for(i=0;i<Ext.getCmp('ad55List').store.getCount();i++){
	  a = a + Ext.getCmp('ad55List').store.getAt(i).get('ead041')
	  if(Ext.getCmp('ad55List').store.getAt(i).get('aac003')==""){
	  	odin.alert("姓名不能为空");
       	return false; 
	  }	  
	  if(Ext.getCmp('ad55List').store.getAt(i).get('ead041')==""){
	  	odin.alert("金额不能为空");
       	return false; 
	  }
	}
	a=Math.round(a*100)/100;
	if(document.all.ead041Ad54.value<a){
		odin.alert("明细金额总和不能大于转入基金金额");
       return false;
	}	
	odin.getGridJsonData("ad55List");
	odin.submit(document.fundTransinAlterForm,doSuccess,null);
	
} 
   function doSuccess(){
  	 odin.alert("保存成功",other);
  	
  	}
function other(){
 odin.reset();	
}
	function clear(){
  		odin.reset();
  	}
	function add(){
     var aaz308 =document.all.aaz308_s.value;
   	 odin.addGridRowData('ad55List',{check:true,ead137:'0',aaz308:aaz308,aac003:'',aaa157:'',ead041:'',aae135:'',ead164:'0'});
	}
	

	function deleteRow(){
		var grid = Ext.getCmp('ad55List');
		var store = grid.store;
		for (i = 0; i < store.getCount(); i++) {
			if(store.getAt(i).get('check')){
				store.remove(store.getAt(i));
			}
		}
	}
	
	function queryAd91info(){
	  var aae140=null;
	  if(MDParam.param2=='10,11'){
	     aae140='10';
	  }else {
	     aae140='50';
	  }
	  var aaz001;
	  if(document.all.aaz001.value==""){
	    aaz001=0.0;
	  }else{
	    aaz001=document.all.aaz001.value;
	  }
	  var ead014 = document.all.ead014.value;
	  var aae002;
	  if(document.all.aae002.value==""){
	     aae002=0.0;
	  }else{
	    aae002=document.all.aae002.value;
	  }
	  var ead131 = document.all.ead131_s.value;
	  var ead138 = document.all.ead138_s.value;
	  var aae135 = document.all.aae135_s.value;
	  var aac003 = document.all.aac003_s.value;
	  getPersonName(aae140,aaz001,ead014,aae002,ead131,ead138,aae135,aac003,getPersonNameSuccess,null);
	}
		
	function getPersonNameSuccess(response){
		for(var i=0;i<response.data.length;i++){
			odin.addGridRowData('ad55List',{check:false,ead137:'0',aaz308:response.data[i].aaz308,aac003:response.data[i].aac003,aaa157:'100009',ead041:'0',aae135:response.data[i].aae135,ead164:'0'});
		}
	}
	

