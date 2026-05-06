    function getlandlessFundSee(){
       var aaz002=document.all.aaz002.value;
       if(aaz002!=null&&aaz002 != ""){
        	getlandlessCollect(aaz002,getInsureCollectSuccess,null);
       	}
    }
    
     function getInsureCollectSuccess(response){
     	if(response.data!=null&&response.data!=""){
     		var ac43Store=Ext.getCmp("ac43").store;
	  		var ab43Data=new Array(response.data.length);
	  		for(var i=0;i<response.data.length;i++){
	  			ab43Data[i]=new Ext.data.Record({});
	  			ab43Data[i].data.aac003=response.data[i].aac003;
	  			ab43Data[i].data.aae135=response.data[i].aae135;	
	  			if(response.data[i].aaz289=="1303"||response.data[i].aaz289=="1305"||response.data[i].aaz289=="1306"||response.data[i].aaz289=="1307"){
	  				ab43Data[i].data.aae058=Math.round(response.data[i].aae058);
	  				ab43Data[i].data.bzdje=Math.round(response.data[i].zdzh); 
	  			}else{
	  				 ab43Data[i].data.aae058=(Math.round(response.data[i].aae058*100))/100;
	  				 ab43Data[i].data.bzdje=(Math.round(response.data[i].zdzh*100))/100;  
	  			}
	  			ab43Data[i].data.grje=response.data[i].grzhje;	
	  			ab43Data[i].data.aae180=response.data[i].aic020; 
	  			ab43Data[i].data.eac003=response.data[i].eac003; 
	  			ab43Data[i].data.aic020=(Math.round(response.data[i].aic020*response.data[i].eac003*100))/100;	
	  		} 
	  		ac43Store.removeAll();
	  		ac43Store.add(ab43Data);
     	}else{
     		alert("缴费信息为空");
     		return false;
     	}
  		
    }

